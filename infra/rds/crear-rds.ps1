param(
    [string]$Region = "us-east-1",
    [string]$DbInstanceId = "rds-personas",
    [string]$MasterUser = "admin_personas",
    [string]$AllowedCidr = "0.0.0.0/0"
)

$ErrorActionPreference = "Stop"
$env:AWS_DEFAULT_REGION = $Region

$securePwd = Read-Host "Clave del usuario administrador (minimo 8 caracteres, sin / @ "" ni espacios)" -AsSecureString
$MasterPassword = [Runtime.InteropServices.Marshal]::PtrToStringAuto(
    [Runtime.InteropServices.Marshal]::SecureStringToBSTR($securePwd))

Write-Host "1/4 Buscando la VPC por defecto..."
$vpcId = aws ec2 describe-vpcs --filters Name=isDefault,Values=true --query "Vpcs[0].VpcId" --output text
if (-not $vpcId -or $vpcId -eq "None") { throw "No se encontro una VPC por defecto en $Region." }
Write-Host "    VPC: $vpcId"

Write-Host "2/4 Creando el security group que abre el puerto 5432..."
$sgId = aws ec2 describe-security-groups --filters Name=group-name,Values=rds-personas-sg Name=vpc-id,Values=$vpcId --query "SecurityGroups[0].GroupId" --output text
if (-not $sgId -or $sgId -eq "None") {
    $sgId = aws ec2 create-security-group --group-name rds-personas-sg --description "PostgreSQL publico para HU02 reto AWS" --vpc-id $vpcId --query GroupId --output text
    aws ec2 authorize-security-group-ingress --group-id $sgId --protocol tcp --port 5432 --cidr $AllowedCidr | Out-Null
}
Write-Host "    Security group: $sgId (5432 desde $AllowedCidr)"

Write-Host "3/4 Creando la instancia RDS (tarda entre 5 y 10 minutos)..."
aws rds create-db-instance `
    --db-instance-identifier $DbInstanceId `
    --engine postgres `
    --engine-version 17 `
    --db-name personas_db `
    --db-instance-class db.t4g.micro `
    --allocated-storage 20 `
    --storage-type gp3 `
    --master-username $MasterUser `
    --master-user-password $MasterPassword `
    --vpc-security-group-ids $sgId `
    --publicly-accessible `
    --no-multi-az `
    --backup-retention-period 0 `
    --no-deletion-protection `
    --tags Key=proyecto,Value=reto-aws | Out-Null

aws rds wait db-instance-available --db-instance-identifier $DbInstanceId

Write-Host "4/4 Listo."
$endpoint = aws rds describe-db-instances --db-instance-identifier $DbInstanceId --query "DBInstances[0].Endpoint.Address" --output text
Write-Host ""
Write-Host "Endpoint: $endpoint"
Write-Host "Siguiente paso: ejecuta db\01-esquema-usuario.sql con el usuario $MasterUser (ver docs\HU01-HU02.md)."
Write-Host "URL para la app: jdbc:postgresql://${endpoint}:5432/personas_db"
