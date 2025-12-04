@echo off
REM Algorithm Playground - Run Script for Windows
REM This script runs the pre-compiled Algorithm Playground application

echo ╔════════════════════════════════════════╗
echo ║     Algorithm Playground Runner        ║
echo ╚════════════════════════════════════════╝
echo.

REM Check if bin directory exists
if not exist "bin" (
    echo ✗ Project not compiled yet!
    echo.
    echo Please run build.bat first to compile the project.
    echo.
    pause
    exit /b 1
)

REM Check if Main.class exists
if not exist "bin\com\algorithms\Main.class" (
    echo ✗ Main.class not found!
    echo.
    echo Please run build.bat first to compile the project.
    echo.
    pause
    exit /b 1
)

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ✗ Java is not installed or not in PATH!
    echo.
    echo Please install Java from: https://adoptium.net/
    echo.
    pause
    exit /b 1
)

echo Starting Algorithm Playground...
echo.

REM Run the application
java -cp bin com.algorithms.Main

echo.
echo Application closed.
pause
