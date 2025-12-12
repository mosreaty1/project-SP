@echo off
REM Travel Agency Booking System - Compile and Run Script (Windows)

echo ===== Travel Agency Booking System =====
echo Compiling...

REM Compile the Java file
javac src\com\travelagency\TravelBookingSystem.java

REM Check if compilation was successful
if %errorlevel% equ 0 (
    echo Compilation successful!
    echo Running the application...
    echo.

    REM Run the program
    java -cp src com.travelagency.TravelBookingSystem
) else (
    echo Compilation failed! Please check for errors.
    pause
    exit /b 1
)

pause
