param([string]$Region = "us-east-1", [string]$DbInstanceId = "rds-personas")
$env:AWS_DEFAULT_REGION = $Region
aws rds start-db-instance --db-instance-identifier $DbInstanceId --query "DBInstance.DBInstanceStatus" --output text
aws rds wait db-instance-available --db-instance-identifier $DbInstanceId
Write-Host "RDS disponible."
