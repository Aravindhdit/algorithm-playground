@echo off
REM Algorithm Playground - Clean Script for Windows
REM This script removes all compiled files

echo ╔════════════════════════════════════════╗
echo ║   Algorithm Playground Clean Script   ║
echo ╚════════════════════════════════════════╝
echo.

if exist "bin" (
    echo Removing bin directory...
    rmdir /s /q bin
    echo ✓ Cleaned successfully!
) else (
    echo Nothing to clean - bin directory doesn't exist.
)

if exist "sources.txt" (
    del sources.txt
)

echo.
echo Project cleaned. Run build.bat to recompile.
echo.
pause
