# Quick Start Guide

## 🚀 Getting Started in 5 Minutes

### Prerequisites
- Java 11 or higher installed
- Maven 3.6+ (optional, but recommended)
- Git (for cloning)

### Option 1: Using Maven (Recommended)

```bash
# Clone or download the repository
cd algorithm-playground

# Compile the project
mvn clean compile

# Run the main application
mvn exec:java

# Run all tests
mvn test

# Run specific test
mvn test -Dtest=QuickSortTest

# Package as JAR
mvn package

# Run the JAR
java -jar target/algorithm-playground-1.0.0.jar
```

### Option 2: Using javac (No Maven Required)

```bash
# Compile all source files
javac -d bin -sourcepath src/main/java $(find src/main/java -name "*.java")

# Run the main class
java -cp bin com.playground.AlgorithmPlayground

# Compile tests (requires JUnit)
javac -cp "bin:junit-5.jar" -d bin $(find src/test/java -name "*.java")
```

### Option 3: Using an IDE

#### IntelliJ IDEA
1. Open IntelliJ IDEA
2. File → Open → Select `algorithm-playground` folder
3. Wait for Maven to import dependencies
4. Right-click on `AlgorithmPlayground.java` → Run

#### Eclipse
1. File → Import → Maven → Existing Maven Projects
2. Select `algorithm-playground` folder
3. Right-click on project → Run As → Java Application

#### VS Code
1. Install "Java Extension Pack"
2. Open `algorithm-playground` folder
3. Press F5 to run

## 📚 Project Structure

```
algorithm-playground/
├── src/main/java/com/playground/
│   ├── AlgorithmPlayground.java    # Main entry point
│   ├── graphs/
│   │   ├── Graph.java              # Graph data structure
│   │   ├── DepthFirstSearch.java   # DFS implementation
│   │   └── BreadthFirstSearch.java # BFS implementation
│   ├── sorting/
│   │   ├── QuickSort.java          # Quick sort algorithm
│   │   ├── MergeSort.java          # Merge sort algorithm
│   │   └── HeapSort.java           # Heap sort algorithm
│   ├── dp/
│   │   ├── Fibonacci.java          # Fibonacci with multiple approaches
│   │   ├── LongestCommonSubsequence.java
│   │   └── Knapsack.java           # 0/1 Knapsack problem
│   ├── searching/
│   │   └── BinarySearch.java       # Binary search variants
│   └── utils/
│       └── ArrayUtils.java         # Utility functions
└── src/test/java/                  # Unit tests
```

## 🎯 Usage Examples

### Example 1: Using Quick Sort

```java
import com.playground.sorting.QuickSort;
import com.playground.utils.ArrayUtils;

public class Example {
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        
        QuickSort quickSort = new QuickSort();
        quickSort.sort(arr);
        
        ArrayUtils.printArray("Sorted", arr);
    }
}
```

### Example 2: Using Graph Algorithms

```java
import com.playground.graphs.*;

public class Example {
    public static void main(String[] args) {
        // Create graph
        Graph graph = new Graph(5);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        
        // DFS traversal
        DepthFirstSearch dfs = new DepthFirstSearch();
        dfs.traverse(graph, 0);
        
        // BFS traversal
        BreadthFirstSearch bfs = new BreadthFirstSearch();
        List<Integer> path = bfs.findShortestPath(graph, 0, 4);
    }
}
```

### Example 3: Dynamic Programming

```java
import com.playground.dp.*;

public class Example {
    public static void main(String[] args) {
        // Fibonacci
        Fibonacci fib = new Fibonacci();
        long result = fib.calculate(10);  // Uses optimized DP
        
        // Knapsack
        Knapsack knapsack = new Knapsack();
        int[] weights = {1, 3, 4, 5};
        int[] values = {1, 4, 5, 7};
        int maxValue = knapsack.solve(weights, values, 7);
        
        // LCS
        LongestCommonSubsequence lcs = new LongestCommonSubsequence();
        String s1 = "ABCDGH";
        String s2 = "AEDFHR";
        int length = lcs.findLCS(s1, s2);
    }
}
```

## 🧪 Running Tests

```bash
# Run all tests
mvn test

# Run tests with coverage
mvn test jacoco:report

# Run specific test class
mvn test -Dtest=QuickSortTest

# Run specific test method
mvn test -Dtest=QuickSortTest#testAlreadySorted
```

## 📖 Learning Path

### Beginner
1. Start with `ArrayUtils.java` - understand utility functions
2. Study `BinarySearch.java` - master binary search
3. Learn `QuickSort.java` and `MergeSort.java` - sorting fundamentals

### Intermediate
1. Explore `Graph.java` - graph data structure
2. Study `DepthFirstSearch.java` and `BreadthFirstSearch.java`
3. Understand `Fibonacci.java` - DP introduction

### Advanced
1. Master `Knapsack.java` - classic DP problem
2. Study `LongestCommonSubsequence.java` - string algorithms
3. Implement your own algorithm using the existing patterns

## 🔧 Troubleshooting

### "Command not found: mvn"
Install Maven:
```bash
# Ubuntu/Debian
sudo apt-get install maven

# macOS
brew install maven

# Or download from https://maven.apache.org/download.cgi
```

### "javac not found"
Install JDK:
```bash
# Ubuntu/Debian
sudo apt-get install openjdk-11-jdk

# macOS
brew install openjdk@11

# Verify installation
java -version
javac -version
```

### Tests not running
Ensure JUnit is in classpath:
```bash
mvn clean test
```

## 📝 Next Steps

1. **Explore the code**: Read through implementations
2. **Run examples**: Execute `AlgorithmPlayground.java`
3. **Modify algorithms**: Try tweaking parameters
4. **Add your own**: Create new algorithms following the patterns
5. **Contribute**: See CONTRIBUTING.md

## 🆘 Getting Help

- Check the [README.md](README.md) for overview
- Read [COMPLEXITY_GUIDE.md](docs/COMPLEXITY_GUIDE.md) for theory
- See [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines
- Review inline documentation in source files

## 💡 Pro Tips

1. **Use IDE debugger**: Step through algorithms to understand them
2. **Visualize**: Draw out array states during sorting
3. **Test edge cases**: Empty arrays, single elements, duplicates
4. **Measure performance**: Use `System.currentTimeMillis()` for timing
5. **Read documentation**: Every class has detailed Javadoc

Happy Learning! 🎓