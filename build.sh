#!/bin/bash

# Algorithm Playground Build Script
# This script compiles and runs the Algorithm Playground application

echo "╔════════════════════════════════════════╗"
echo "║  Algorithm Playground Build Script    ║"
echo "╚════════════════════════════════════════╝"
echo ""

# Create bin directory if it doesn't exist
if [ ! -d "bin" ]; then
    echo "Creating bin directory..."
    mkdir bin
fi

# Compile all Java files
echo "Compiling Java files..."
find src -name "*.java" | xargs javac -d bin -sourcepath src

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    echo "To run the application, execute:"
    echo "  java -cp bin com.algorithms.Main"
    echo ""
    
    # Optionally run the application
    read -p "Would you like to run the application now? (y/n) " -n 1 -r
    echo ""
    if [[ $REPLY =~ ^[Yy]$ ]]; then
        java -cp bin com.algorithms.Main
    fi
else
    echo "✗ Compilation failed!"
    exit 1
fi
