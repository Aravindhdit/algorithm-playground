#!/bin/bash

# Algorithm Playground - Setup and Build Script
# This script sets up the project and compiles all source files

set -e  # Exit on error

echo "╔════════════════════════════════════════╗"
echo "║   Algorithm Playground Setup           ║"
echo "╚════════════════════════════════════════╝"
echo ""

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Function to print colored messages
print_success() {
    echo -e "${GREEN}✓${NC} $1"
}

print_error() {
    echo -e "${RED}✗${NC} $1"
}

print_info() {
    echo -e "${YELLOW}→${NC} $1"
}

# Check Java installation
print_info "Checking Java installation..."
if command -v java &> /dev/null; then
    JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2)
    print_success "Java found: $JAVA_VERSION"
else
    print_error "Java not found. Please install JDK 11 or higher."
    exit 1
fi

# Check if javac is available
if command -v javac &> /dev/null; then
    print_success "Java compiler (javac) found"
else
    print_error "javac not found. Please install JDK (not just JRE)."
    exit 1
fi

# Check Maven installation
print_info "Checking Maven installation..."
if command -v mvn &> /dev/null; then
    MVN_VERSION=$(mvn -version | head -n 1)
    print_success "Maven found: $MVN_VERSION"
    USE_MAVEN=true
else
    print_info "Maven not found. Will use javac for compilation."
    USE_MAVEN=false
fi

echo ""
echo "════════════════════════════════════════"
echo "Building Project"
echo "════════════════════════════════════════"
echo ""

if [ "$USE_MAVEN" = true ]; then
    print_info "Building with Maven..."
    
    # Clean previous builds
    print_info "Cleaning previous builds..."
    mvn clean
    
    # Compile
    print_info "Compiling source files..."
    mvn compile
    
    # Run tests
    print_info "Running tests..."
    mvn test
    
    # Package
    print_info "Packaging JAR file..."
    mvn package
    
    print_success "Build complete!"
    echo ""
    echo "To run the application:"
    echo "  mvn exec:java"
    echo "  or"
    echo "  java -jar target/algorithm-playground-1.0.0.jar"
else
    print_info "Building with javac..."
    
    # Create bin directory
    mkdir -p bin
    
    # Find and compile all Java files
    print_info "Compiling source files..."
    find src/main/java -name "*.java" -print | xargs javac -d bin -sourcepath src/main/java
    
    print_success "Build complete!"
    echo ""
    echo "To run the application:"
    echo "  java -cp bin com.playground.AlgorithmPlayground"
fi

echo ""
echo "════════════════════════════════════════"
echo "Quick Start Commands"
echo "════════════════════════════════════════"
echo ""

if [ "$USE_MAVEN" = true ]; then
    echo "Run application:      mvn exec:java"
    echo "Run tests:            mvn test"
    echo "Package JAR:          mvn package"
    echo "Clean build:          mvn clean"
else
    echo "Run application:      java -cp bin com.playground.AlgorithmPlayground"
    echo "Compile again:        find src/main/java -name '*.java' | xargs javac -d bin"
fi

echo ""
echo "For more information, see:"
echo "  - README.md"
echo "  - QUICK_START.md"
echo "  - docs/COMPLEXITY_GUIDE.md"
echo ""

print_success "Setup complete! Happy coding! 🎯"
