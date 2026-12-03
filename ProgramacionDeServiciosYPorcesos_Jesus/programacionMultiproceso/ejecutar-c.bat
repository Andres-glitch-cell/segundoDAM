@echo off
powershell.exe -NoProfile -ExecutionPolicy Bypass -File "%~dp0ejecutar-c.ps1" "%~1"
exit /b %ERRORLEVEL%
