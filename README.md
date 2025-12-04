# Algorithm Playground 🎯

A comprehensive, well-documented collection of classic algorithms and data structures implemented in Java. This repository demonstrates clean code practices, thorough documentation, and disciplined software engineering.

## 📚 Table of Contents

- [Features](#features)
- [Project Structure](#project-structure)
- [Algorithm Categories](#algorithm-categories)
- [Getting Started](#getting-started)
- [Running the Application](#running-the-application)
- [Testing](#testing)
- [Contributing](#contributing)

## ✨ Features

- **Clean Code**: Following Java best practices and conventions
- **Comprehensive Documentation**: Every algorithm includes detailed javadoc comments
- **Time/Space Complexity**: Each algorithm documents its complexity analysis
- **Unit Tests**: Full test coverage for all implementations
- **Interactive CLI**: Run and visualize algorithms through a command-line interface
- **Performance Benchmarking**: Compare algorithm performance with real data

## 📁 Project Structure

```
algorithm-playground/
├── src/
│   └── com/
│       └── algorithms/
│           ├── graph/          # Graph algorithms
│           ├── sorting/        # Sorting algorithms
│           ├── dynamic/        # Dynamic programming
│           ├── searching/      # Search algorithms
│           ├── tree/           # Tree data structures & algorithms
│           ├── string/         # String algorithms
│           ├── utils/          # Utility classes
│           └── Main.java       # Entry point
├── test/                       # Unit tests
├── docs/                       # Additional documentation
└── README.md
```

## 🎓 Algorithm Categories

### Graph Algorithms
- **Depth-First Search (DFS)**: Graph traversal, cycle detection
- **Breadth-First Search (BFS)**: Shortest path in unweighted graphs
- **Dijkstra's Algorithm**: Shortest path in weighted graphs
- **Bellman-Ford**: Handles negative edge weights
- **Kruskal's Algorithm**: Minimum spanning tree
- **Topological Sort**: Ordering of directed acyclic graphs

### Sorting Algorithms
- **Quick Sort**: O(n log n) average, divide-and-conquer
- **Merge Sort**: O(n log n) guaranteed, stable sort
- **Heap Sort**: O(n log n), in-place sorting
- **Insertion Sort**: O(n²), good for small/nearly sorted arrays
- **Bubble Sort**: O(n²), educational purposes

### Dynamic Programming
- **Fibonacci Sequence**: Classic DP introduction
- **Longest Common Subsequence (LCS)**: String comparison
- **Longest Increasing Subsequence (LIS)**: Array analysis
- **0/1 Knapsack Problem**: Optimization problem
- **Coin Change Problem**: Minimum coins needed
- **Edit Distance**: String transformation cost

### Search Algorithms
- **Binary Search**: O(log n) on sorted arrays
- **Linear Search**: O(n) simple search
- **Jump Search**: O(√n) on sorted arrays

### String Algorithms
- **KMP Pattern Matching**: Efficient substring search
- **Rabin-Karp**: Rolling hash pattern matching

### Tree Algorithms
- **Binary Search Tree**: Insert, search, delete operations
- **Tree Traversals**: Inorder, preorder, postorder

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 11 or higher

### Compilation

```bash
# Navigate to project directory
cd algorithm-playground

# Compile all source files
javac -d bin -sourcepath src src/com/algorithms/**/*.java src/com/algorithms/*.java
```

### Running the Application

```bash
java -cp bin com.algorithms.Main
```

## 🎮 Usage

The application provides an interactive CLI menu to explore different algorithm categories.

## 📊 Complexity Reference

| Algorithm | Time (Best) | Time (Avg) | Time (Worst) | Space |
|-----------|-------------|------------|--------------|-------|
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) |
| Binary Search | O(1) | O(log n) | O(log n) | O(1) |
| DFS/BFS | O(V+E) | O(V+E) | O(V+E) | O(V) |
| Dijkstra | O(E log V) | O(E log V) | O(E log V) | O(V) |

## 🤝 Contributing

Contributions are welcome! Please ensure:

1. Code follows Java naming conventions
2. All methods include javadoc comments
3. Time/space complexity is documented
4. Unit tests are provided

## 📝 License

MIT License

---

**Note**: This is an educational project showcasing algorithm implementations with production-quality code standards.
