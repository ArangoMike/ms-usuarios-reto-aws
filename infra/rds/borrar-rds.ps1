param([string]$Region = "us-east-1", [string]$DbInstanceId = "rds-personas")
$ErrorActionPreference = "Stop"
$env:AWS_DEFAULT_REGION = $Region

$confirm = Read-Host "Esto borra $DbInstanceId y todos sus datos. Escribe BORRAR para continuar"
if ($confirm -ne "BORRAR") { Write-Host "Cancelado."; exit 0 }

aws rds delete-db-instance --db-instance-identifier $DbInstanceId --skip-final-snapshot --delete-automated-backups | Out-Null
Write-Host "Esperando a que termine el borrado..."
aws rds wait db-instance-deleted --db-instance-identifier $DbInstanceId

$sgId = aws ec2 describe-security-groups --filters Name=group-name,Values=rds-personas-sg --query "SecurityGroups[0].GroupId" --output text
if ($sgId -and $sgId -ne "None") { aws ec2 delete-security-group --group-id $sgId; Write-Host "Security group $sgId borrado." }
Write-Host "Listo."
