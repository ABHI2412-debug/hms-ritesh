@echo off
REM One double-click: starts all microservices (single launcher, minimized windows + logs)
cd /d "%~dp0"
powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0run_microservices.ps1"
pause
