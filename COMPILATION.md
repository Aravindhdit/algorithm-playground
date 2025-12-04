# Compilation and Setup Guide

## Prerequisites

Before running the Algorithm Playground, ensure you have:

- **Java Development Kit (JDK) 11 or higher**
  - Check installation: `java -version` and `javac -version`
  - Download from: https://adoptium.net/ or https://www.oracle.com/java/technologies/downloads/

## Installation Instructions

### Step 1: Install Java JDK

#### On Ubuntu/Debian:
```bash
sudo apt-get update
sudo apt-get install openjdk-21-jdk
```

#### On macOS:
```bash
brew install openjdk@21
```

#### On Windows:
Download and install from https://adoptium.net/

Verify installation:
```bash
java -version
javac -version
```

### Step 2: Clone or Download the Repository

```bash
git clone <repository-url>
cd algorithm-playground
```

Or download and extract the ZIP file.

### Step 3: Compile the Project

#### Option A: Using the build script (Linux/macOS)
```bash
chmod +x build.sh
./build.sh
```

#### Option B: Manual compilation
```bash
# Create bin directory
mkdir -p bin

# Compile all Java files
javac -d bin -sourcepath src $(find src -name "*.java")

# Alternative if find doesn't work:
javac -d bin -sourcepath src src/com/algorithms/**/*.java src/com/algorithms/*.java
```

#### Option C: Windows Command Prompt
```cmd
mkdir bin
dir /s /B src\*.java > sources.txt
javac -d bin @sources.txt
del sources.txt
```

### Step 4: Run the Application

```bash
java -cp bin com.algorithms.Main
```

On Windows:
```cmd
java -cp bin com.algorithms.Main
```

## Project Structure

```
algorithm-playground/
├── src/
│   └── com/
│       └── algorithms/
│           ├── Main.java              # Entry point
│           ├── graph/                 # Graph algorithms
│           │   ├── Graph.java
│           │   ├── DFS.java
│           │   ├── BFS.java
│           │   ├── Dijkstra.java
│           │   └── TopologicalSort.java
│           ├── sorting/               # Sorting algorithms
│           │   ├── QuickSort.java
│           │   ├── MergeSort.java
│           │   ├── HeapSort.java
│           │   ├── InsertionSort.java
│           │   └── BubbleSort.java
│           ├── searching/             # Searching algorithms
│           │   ├── BinarySearch.java
│           │   ├── LinearSearch.java
│           │   └── JumpSearch.java
│           ├── dynamic/               # Dynamic programming
│           │   ├── Fibonacci.java
│           │   ├── LongestCommonSubsequence.java
│           │   ├── Knapsack.java
│           │   ├── CoinChange.java
│           │   └── LongestIncreasingSubsequence.java
│           ├── tree/                  # Tree algorithms
│           │   └── BinarySearchTree.java
│           ├── string/                # String algorithms
│           │   ├── KMP.java
│           │   └── RabinKarp.java
│           └── utils/                 # Utility classes
│               └── ArrayUtils.java
├── bin/                               # Compiled .class files (created after compilation)
├── docs/                              # Additional documentation
│   └── ALGORITHMS.md
├── build.sh                           # Build script
├── COMPILATION.md                     # This file
└── README.md                          # Project overview
```

## Common Issues and Solutions

### Issue: "javac: command not found"
**Solution:** Install JDK (see Step 1 above) and ensure it's in your PATH.

### Issue: "ClassNotFoundException"
**Solution:** Ensure you're running from the project root directory and using the correct classpath:
```bash
java -cp bin com.algorithms.Main
```

### Issue: Compilation errors
**Solution:** 
1. Ensure you have JDK 11 or higher
2. Check that all source files are present
3. Try cleaning and recompiling:
```bash
rm -rf bin
mkdir bin
javac -d bin -sourcepath src $(find src -name "*.java")
```

### Issue: "NoClassDefFoundError"
**Solution:** Make sure all Java files compiled successfully. Check for compilation errors.

## Using an IDE

### IntelliJ IDEA
1. Open IntelliJ IDEA
2. File → Open → Select algorithm-playground directory
3. Wait for IntelliJ to index the project
4. Right-click on Main.java → Run 'Main.main()'

### Eclipse
1. Open Eclipse
2. File → Import → Existing Projects into Workspace
3. Select algorithm-playground directory
4. Right-click on Main.java → Run As → Java Application

### VS Code
1. Install Java Extension Pack
2. Open algorithm-playground folder
3. Open Main.java
4. Click "Run" button or F5

## Running Specific Algorithm Examples

You can also create standalone test files:

```java
// Test file: TestQuickSort.java
import com.algorithms.sorting.QuickSort;
import java.util.Arrays;

public class TestQuickSort {
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Original: " + Arrays.toString(arr));
        
        QuickSort.sort(arr);
        System.out.println("Sorted: " + Arrays.toString(arr));
    }
}
```

Compile and run:
```bash
javac -cp bin -d bin TestQuickSort.java
java -cp bin TestQuickSort
```

## Performance Testing

To test algorithm performance with larger datasets, modify the Main.java or create custom test files.

Example:
```java
int[] largeArray = ArrayUtils.generateRandomArray(100000, 1000000);
long startTime = System.nanoTime();
QuickSort.sort(largeArray);
long endTime = System.nanoTime();
System.out.println("Time: " + (endTime - startTime) / 1000000 + " ms");
```

## Next Steps

1. Explore the interactive menu in Main.java
2. Read the algorithm documentation in docs/ALGORITHMS.md
3. Try modifying algorithms to understand how they work
4. Create your own test cases
5. Implement additional algorithms

## Support

For issues or questions:
- Check docs/ALGORITHMS.md for algorithm details
- Review the inline code documentation (Javadoc)
- Create an issue on the repository

## License

MIT License - Feel free to use this code for learning and projects.
