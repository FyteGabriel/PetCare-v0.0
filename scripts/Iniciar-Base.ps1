param([string]$XamppPath='C:\xampp')
$ErrorActionPreference='Stop'
$mysqlServer=Join-Path $XamppPath 'mysql\bin\mysqld.exe'
$mysqlIni=Join-Path $XamppPath 'mysql\bin\my.ini'
if(-not (Test-Path -LiteralPath $mysqlServer)) { throw "No se encontró XAMPP en $XamppPath" }
$listener=Get-NetTCPConnection -State Listen -LocalPort 3306 -ErrorAction SilentlyContinue
if($listener) { Write-Host 'El puerto 3306 ya está en uso. Comprueba que corresponda a tu MariaDB de XAMPP.';return }
Start-Process -FilePath $mysqlServer -ArgumentList "--defaults-file=$mysqlIni",'--standalone','--bind-address=127.0.0.1' -WorkingDirectory (Split-Path $mysqlServer) -WindowStyle Hidden
Write-Host 'Se inició MariaDB de XAMPP. También puedes administrarlo desde xampp-control.exe.'
