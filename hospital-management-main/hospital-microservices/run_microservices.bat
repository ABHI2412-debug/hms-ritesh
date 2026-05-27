@echo off
REM Start ALL services with one double-click (opens 5 terminal windows).
REM Prefer one launcher + logs? Use run_all.bat instead.
setlocal

set "ROOT=%~dp0"
if exist "%USERPROFILE%\.maven\maven-3.9.16\bin\mvn.cmd" (
  set "MVN=%USERPROFILE%\.maven\maven-3.9.16\bin\mvn.cmd"
) else (
  set "MVN=mvn"
)

if exist "C:\Program Files\Java\jdk-22\bin\java.exe" (
  set "JAVA_HOME=C:\Program Files\Java\jdk-22"
) else if exist "C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot\bin\java.exe" (
  set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.17.10-hotspot"
)

echo Starting Hospital Microservices...
echo Eureka: http://localhost:8761
echo Gateway: http://localhost:8080

start "eureka-server" cmd /k cd /d "%ROOT%eureka-server" ^& set "JAVA_HOME=%JAVA_HOME%" ^& "%MVN%" -q spring-boot:run
timeout /t 15 /nobreak >nul

start "patient-service" cmd /k cd /d "%ROOT%patient-service" ^& set "JAVA_HOME=%JAVA_HOME%" ^& "%MVN%" -q spring-boot:run
start "doctor-service" cmd /k cd /d "%ROOT%doctor-service" ^& set "JAVA_HOME=%JAVA_HOME%" ^& "%MVN%" -q spring-boot:run
timeout /t 10 /nobreak >nul

start "appointment-service" cmd /k cd /d "%ROOT%appointment-service" ^& set "JAVA_HOME=%JAVA_HOME%" ^& "%MVN%" -q spring-boot:run
timeout /t 10 /nobreak >nul

start "api-gateway" cmd /k cd /d "%ROOT%api-gateway" ^& set "JAVA_HOME=%JAVA_HOME%" ^& "%MVN%" -q spring-boot:run

echo.
echo All 5 services launched. Eureka: http://localhost:8761  Gateway: http://localhost:8080
echo Close each service window to stop it, or run: stop_microservices.ps1
endlocal
