@echo off
setlocal
cd /d "%~dp0"

echo ============================================
echo CGT Maven Day 3 Framework Execution Started
echo ============================================

set "BROWSER=firefox"
set "URL=https://www.amazon.in"
if not "%~1"=="" set "BROWSER=%~1"
if not "%~2"=="" set "URL=%~2"

mvn clean test "-Dbrowser=%BROWSER%" "-Durl=%URL%"
set "RESULT=%ERRORLEVEL%"

echo ============================================
if "%RESULT%"=="0" (
    echo Execution completed successfully. Check the console and target\surefire-reports.
) else (
    echo Execution failed with Maven exit code %RESULT%.
)
echo ============================================
pause
exit /b %RESULT%