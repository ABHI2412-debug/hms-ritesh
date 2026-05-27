# Start all HMS microservices from one terminal (logs in ./logs)
param(
    [switch]$ShowWindows
)

$ErrorActionPreference = "Stop"
$Root = $PSScriptRoot

if (Test-Path "$env:USERPROFILE\.maven\maven-3.9.16\bin\mvn.cmd") {
    $Mvn = "$env:USERPROFILE\.maven\maven-3.9.16\bin\mvn.cmd"
} else {
    $Mvn = "mvn"
}

if (Test-Path "C:\Program Files\Java\jdk-22") {
    $JavaHome = "C:\Program Files\Java\jdk-22"
} elseif (Test-Path "C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot") {
    $JavaHome = "C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot"
} else {
    Write-Host "JDK not found. Install JDK 17+ or set JAVA_HOME."
    exit 1
}

$LogDir = Join-Path $Root "logs"
New-Item -ItemType Directory -Force -Path $LogDir | Out-Null
$PidFile = Join-Path $Root ".service-pids.txt"
if (Test-Path $PidFile) { Remove-Item $PidFile -Force }

function Start-Microservice {
    param(
        [string]$Name,
        [string]$Dir,
        [int]$WaitSeconds = 0
    )

    $workDir = Join-Path $Root $Dir
    $logFile = Join-Path $LogDir "$Name.log"
    $windowStyle = if ($ShowWindows) { "Normal" } else { "Minimized" }

    Write-Host "Starting $Name ..."
    $cmd = "set `"JAVA_HOME=$JavaHome`" && `"$Mvn`" -q spring-boot:run >> `"$logFile`" 2>&1"
    $proc = Start-Process -FilePath "cmd.exe" `
        -ArgumentList "/c", $cmd `
        -WorkingDirectory $workDir `
        -WindowStyle $windowStyle `
        -PassThru

    Add-Content -Path $PidFile -Value "$Name=$($proc.Id)"

    if ($WaitSeconds -gt 0) {
        Start-Sleep -Seconds $WaitSeconds
    }
}

Write-Host ""
Write-Host "Hospital Microservices - starting all services"
Write-Host "  Eureka:  http://localhost:8761"
Write-Host "  Gateway: http://localhost:8080"
Write-Host "  Logs:    $LogDir"
Write-Host ""

Start-Microservice -Name "eureka-server" -Dir "eureka-server" -WaitSeconds 20
Start-Microservice -Name "patient-service" -Dir "patient-service" -WaitSeconds 5
Start-Microservice -Name "doctor-service" -Dir "doctor-service" -WaitSeconds 5
Start-Microservice -Name "appointment-service" -Dir "appointment-service" -WaitSeconds 10
Start-Microservice -Name "api-gateway" -Dir "api-gateway"

Write-Host ""
Write-Host "All services started. Waiting ~30s for registration, then open:"
Write-Host "  http://localhost:8761  (Eureka)"
Write-Host "  http://localhost:8080/api/patients  (Gateway)"
Write-Host ""
Write-Host "Stop everything: .\stop_microservices.ps1"
Write-Host "Tail a log:      Get-Content .\logs\eureka-server.log -Wait"
Write-Host ""
