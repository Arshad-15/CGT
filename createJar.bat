@echo off
setlocal
cd /d "%~dp0"

echo Creating the framework JAR with Maven...
mvn clean package
if errorlevel 1 (
    echo JAR creation failed. Review the Maven output above.
    pause
    exit /b 1
)

if exist "target\maven-day3-framework-1.0.0.jar" (
    echo JAR created: target\maven-day3-framework-1.0.0.jar
) else (
    echo Maven succeeded, but the expected JAR was not found.
    pause
    exit /b 1
)
pause