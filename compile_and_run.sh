#!/bin/bash

# Travel Agency Booking System - Compile and Run Script

echo "===== Travel Agency Booking System ====="
echo "Compiling..."

# Compile the Java file
javac src/com/travelagency/TravelBookingSystem.java

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Running the application..."
    echo ""

    # Run the program
    java -cp src com.travelagency.TravelBookingSystem
else
    echo "Compilation failed! Please check for errors."
    exit 1
fi
