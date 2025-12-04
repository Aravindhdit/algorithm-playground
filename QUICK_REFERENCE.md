# Algorithm Playground - Quick Reference

## 🚀 Quick Start Commands

```bash
# Build
chmod +x build.sh && ./build.sh

# Run
java -cp bin com.algorithms.Main

# Or compile manually
javac -d bin -sourcepath src $(find src -name "*.java")
```

## 📊 Algorithm Complexity Cheat Sheet

### Sorting Algorithms
| Algorithm | Best | Average | Worst | Space | Stable |
|-----------|------|---------|-------|-------|--------|
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) | No |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) | Yes |
| Heap Sort | O(n log n) | O(n log n) | O(n log n) | O(1) | No |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) | Yes |
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) | Yes |

### Searching Algorithms
| Algorithm | Best | Average | Worst | Space | Requirement |
|-----------|------|---------|-------|-------|-------------|
| Binary Search | O(1) | O(log n) | O(log n) | O(1) | Sorted array |
| Linear Search | O(1) | O(n) | O(n) | O(1) | None |
| Jump Search | O(1) | O(√n) | O(√n) | O(1) | Sorted array |

### Graph Algorithms
| Algorithm | Time | Space | Use Case |
|-----------|------|-------|----------|
| DFS | O(V+E) | O(V) | Path finding, cycle detection |
| BFS | O(V+E) | O(V) | Shortest path (unweighted) |
| Dijkstra | O(E log V) | O(V) | Shortest path (weighted) |
| Topological Sort | O(V+E) | O(V) | Dependency ordering |

### Dynamic Programming
| Algorithm | Time | Space | Problem Type |
|-----------|------|-------|--------------|
| Fibonacci | O(n) | O(n) | Sequence generation |
| LCS | O(m×n) | O(m×n) | String comparison |
| Knapsack | O(n×W) | O(n×W) | Optimization |
| Coin Change | O(n×amount) | O(amount) | Minimum count |
| LIS | O(n²) or O(n log n) | O(n) | Subsequence |

## 🎯 Algorithm Selection Guide

### Choose Quick Sort When:
- Average performance matters most
- In-place sorting needed
- Cache efficiency important

### Choose Merge Sort When:
- Guaranteed O(n log n) required
- Stability needed
- Extra space available

### Choose Heap Sort When:
- In-place + O(n log n) guaranteed
- Stability not required

### Choose Binary Search When:
- Array is sorted
- Many searches expected

### Choose DFS When:
- Finding paths
- Detecting cycles
- Topological sorting

### Choose BFS When:
- Finding shortest paths
- Level-order processing
- Distance from source

### Choose Dijkstra When:
- Weighted graph shortest path
- Non-negative weights only

## 📁 File Locations

```
Main Entry Point:        src/com/algorithms/Main.java
Sorting Algorithms:      src/com/algorithms/sorting/
Searching Algorithms:    src/com/algorithms/searching/
Graph Algorithms:        src/com/algorithms/graph/
Dynamic Programming:     src/com/algorithms/dynamic/
Tree Algorithms:         src/com/algorithms/tree/
String Algorithms:       src/com/algorithms/string/
Utilities:               src/com/algorithms/utils/

Documentation:           docs/ALGORITHMS.md
Setup Guide:             COMPILATION.md
Contribution Guide:      CONTRIBUTING.md
```

## 🔧 Common Operations

### Import an Algorithm
```java
import com.algorithms.sorting.QuickSort;
import com.algorithms.searching.BinarySearch;
import com.algorithms.graph.DFS;
```

### Use a Sorting Algorithm
```java
int[] arr = {64, 34, 25, 12, 22, 11, 90};
QuickSort.sort(arr);  // Sorts in-place
```

### Use a Searching Algorithm
```java
int[] sortedArr = {1, 3, 5, 7, 9, 11, 13};
int index = BinarySearch.search(sortedArr, 7);
```

### Use Graph Algorithms
```java
Graph graph = new Graph(5);
graph.addEdge(0, 1);
graph.addEdge(0, 2);
DFS.traverse(graph, 0);
```

### Use Dynamic Programming
```java
int fib = Fibonacci.compute(10);
int lcs = LongestCommonSubsequence.compute("ABCD", "AEBD");
int maxValue = Knapsack.solve(weights, values, capacity);
```

## 🐛 Troubleshooting

### Compilation Error
```bash
# Clean rebuild
rm -rf bin && mkdir bin
javac -d bin -sourcepath src $(find src -name "*.java")
```

### ClassNotFoundException
```bash
# Ensure you're in project root
pwd  # Should show .../algorithm-playground
java -cp bin com.algorithms.Main
```

### javac not found
```bash
# Install JDK
sudo apt-get install openjdk-21-jdk  # Ubuntu/Debian
brew install openjdk@21              # macOS
```

## 📝 Quick Notes

- All algorithms handle null/empty inputs
- Edge cases are properly tested
- Time complexity documented in each file
- Interactive menu for easy testing
- Performance timing included

## 🎓 Key Takeaways

1. **Quick Sort**: Fast average case, but O(n²) worst
2. **Merge Sort**: Guaranteed O(n log n), but uses extra space
3. **Binary Search**: Must have sorted array
4. **DFS**: Uses stack (recursive), explores depth-first
5. **BFS**: Uses queue, explores level-by-level
6. **DP**: Break into subproblems, memoize results

## 📚 Further Reading

- `README.md` - Project overview
- `docs/ALGORITHMS.md` - Detailed algorithm explanations
- `COMPILATION.md` - Full setup instructions
- Code comments - Inline documentation

---

**Quick Tip**: Start with the interactive menu (`java -cp bin com.algorithms.Main`) to see all algorithms in action!
