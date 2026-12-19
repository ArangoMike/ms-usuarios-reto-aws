param([string]$Region = "us-east-1", [string]$DbInstanceId = "rds-personas")
$env:AWS_DEFAULT_REGION = $Region
aws rds stop-db-instance --db-instance-identifier $DbInstanceId --query "DBInstance.DBInstanceStatus" --output text
