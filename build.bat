@echo off
REM Algorithm Playground Build Script for Windows
REM This script compiles and runs the Algorithm Playground application

echo ╔════════════════════════════════════════╗
echo ║  Algorithm Playground Build Script    ║
echo ║           Windows Version              ║
echo ╚════════════════════════════════════════╝
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ✗ Java is not installed or not in PATH!
    echo.
    echo Please install Java JDK 11 or higher from:
    echo https://adoptium.net/
    echo.
    pause
    exit /b 1
)

echo ✓ Java is installed
echo.

REM Check if javac is installed
javac -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ✗ Java compiler (javac) is not installed or not in PATH!
    echo.
    echo Please install Java JDK (not just JRE) from:
    echo https://adoptium.net/
    echo.
    pause
    exit /b 1
)

echo ✓ Java compiler is installed
echo.

REM Create bin directory if it doesn't exist
if not exist "bin" (
    echo Creating bin directory...
    mkdir bin
)

REM Compile all Java files
echo Compiling Java files...
echo.

REM Create a temporary file with all .java files
dir /s /B src\*.java > sources.txt

REM Compile using the sources file
javac -d bin -sourcepath src @sources.txt

REM Check if compilation was successful
if %errorlevel% neq 0 (
    echo.
    echo ✗ Compilation failed!
    echo Please check the error messages above.
    echo.
    del sources.txt
    pause
    exit /b 1
)

REM Clean up temporary file
del sources.txt

echo.
echo ✓ Compilation successful!
echo.

REM Ask user if they want to run the application
set /p run="Would you like to run the application now? (Y/N): "

if /i "%run%"=="Y" (
    echo.
    echo Starting Algorithm Playground...
    echo ════════════════════════════════════════
    echo.
    java -cp bin com.algorithms.Main
) else (
    echo.
    echo To run the application later, execute:
    echo   run.bat
    echo.
    echo Or manually:
    echo   java -cp bin com.algorithms.Main
)

echo.
pause
