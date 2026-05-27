# Stop all microservices started by run_microservices.ps1 or .bat
$Root = $PSScriptRoot
$PidFile = Join-Path $Root ".service-pids.txt"

if (Test-Path $PidFile) {
    Get-Content $PidFile | ForEach-Object {
        if ($_ -match "^(.+)=(\d+)$") {
            $name = $Matches[1]
            $pid = [int]$Matches[2]
            $proc = Get-Process -Id $pid -ErrorAction SilentlyContinue
            if ($proc) {
                Stop-Process -Id $pid -Force -ErrorAction SilentlyContinue
                Write-Host "Stopped $name (PID $pid)"
            }
        }
    }
    Remove-Item $PidFile -Force
} else {
    Write-Host "No .service-pids.txt found. Stopping by port (8761, 8080-8083)..."
    $ports = 8761, 8080, 8081, 8082, 8083
    foreach ($port in $ports) {
        $conn = Get-NetTCPConnection -LocalPort $port -State Listen -ErrorAction SilentlyContinue |
            Select-Object -First 1
        if ($conn) {
            Stop-Process -Id $conn.OwningProcess -Force -ErrorAction SilentlyContinue
            Write-Host "Stopped process on port $port"
        }
    }
}

Write-Host "Done."
