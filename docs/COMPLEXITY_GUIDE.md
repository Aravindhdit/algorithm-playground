# Algorithm Complexity Reference

This document provides a comprehensive reference for algorithm complexities and when to use each algorithm.

## Sorting Algorithms

| Algorithm | Best | Average | Worst | Space | Stable | Notes |
|-----------|------|---------|-------|-------|--------|-------|
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) | No | Fast in practice, cache-friendly |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) | Yes | Guaranteed O(n log n), good for linked lists |
| Heap Sort | O(n log n) | O(n log n) | O(n log n) | O(1) | No | In-place, consistent performance |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) | Yes | Good for small/nearly sorted arrays |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) | No | Simple but inefficient |
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) | Yes | Educational purposes only |
| Counting Sort | O(n+k) | O(n+k) | O(n+k) | O(k) | Yes | When range is known and small |
| Radix Sort | O(d(n+k)) | O(d(n+k)) | O(d(n+k)) | O(n+k) | Yes | For integers with fixed digits |

### When to Use Each Sorting Algorithm

**Quick Sort**:
- General-purpose sorting
- When average-case performance matters
- Arrays (not linked lists)
- When memory is limited

**Merge Sort**:
- Need guaranteed O(n log n) performance
- Sorting linked lists
- Stable sort required
- External sorting

**Heap Sort**:
- Memory is extremely limited
- Worst-case O(n log n) needed
- Don't need stability

**Insertion Sort**:
- Small arrays (< 50 elements)
- Nearly sorted data
- Online algorithm needed
- Part of hybrid algorithms

## Graph Algorithms

| Algorithm | Time | Space | Notes |
|-----------|------|-------|-------|
| DFS | O(V+E) | O(V) | Stack-based, good for path finding |
| BFS | O(V+E) | O(V) | Queue-based, shortest path in unweighted |
| Dijkstra | O((V+E) log V) | O(V) | Shortest path, non-negative weights |
| Bellman-Ford | O(VE) | O(V) | Shortest path, handles negative weights |
| Floyd-Warshall | O(V³) | O(V²) | All-pairs shortest path |
| Kruskal's MST | O(E log E) | O(V) | Minimum spanning tree |
| Prim's MST | O((V+E) log V) | O(V) | Minimum spanning tree |
| Topological Sort | O(V+E) | O(V) | DAG ordering |

### Graph Algorithm Selection

**Use DFS when**:
- Finding any path
- Detecting cycles
- Topological sorting
- Finding connected components
- Backtracking problems

**Use BFS when**:
- Finding shortest path (unweighted)
- Level-order traversal
- Finding nodes within k distance
- Testing bipartiteness

**Use Dijkstra when**:
- Single-source shortest path
- All weights are non-negative
- Need actual path, not just distance

## Dynamic Programming Patterns

### 1D DP Problems
- Fibonacci numbers
- Climbing stairs
- House robber
- Decode ways
- Maximum subarray sum

### 2D DP Problems
- Longest common subsequence
- Edit distance
- Unique paths
- 0/1 Knapsack
- Coin change

### Pattern Recognition

**Optimization Problems**:
- Look for "maximum" or "minimum"
- Overlapping subproblems
- Optimal substructure

**Counting Problems**:
- "How many ways"
- Combinatorial problems

**Yes/No Problems**:
- Subset sum
- Partition problems

## Search Algorithm Selection

**Binary Search**: O(log n)
- Sorted array
- Need O(log n) search
- Finding boundary

**Linear Search**: O(n)
- Unsorted array
- Small array
- Search once

**Hash Table**: O(1) average
- Multiple searches
- Have extra space
- Keys are hashable

## Space-Time Tradeoffs

### Common Tradeoffs

1. **Memoization**: Use O(n) space to reduce time from O(2ⁿ) to O(n)
2. **Hash tables**: O(n) space for O(1) lookup
3. **Two pointers**: O(1) space alternative to O(n) hash table
4. **Sliding window**: O(1) space for subarray problems

## Big-O Complexity Classes

From fastest to slowest:

1. **O(1)** - Constant: Hash table lookup, array access
2. **O(log n)** - Logarithmic: Binary search, balanced tree operations
3. **O(n)** - Linear: Array traversal, linear search
4. **O(n log n)** - Linearithmic: Efficient sorting (merge, heap, quick)
5. **O(n²)** - Quadratic: Nested loops, simple sorting
6. **O(n³)** - Cubic: Triple nested loops, naive matrix multiplication
7. **O(2ⁿ)** - Exponential: Recursive fibonacci, subset generation
8. **O(n!)** - Factorial: Permutation generation, traveling salesman

## Input Size Guidelines

| Complexity | Max Input Size | Example |
|------------|----------------|---------|
| O(n!) | ~11 | Permutations |
| O(2ⁿ) | ~20 | Subset generation |
| O(n³) | ~500 | Floyd-Warshall |
| O(n²) | ~10,000 | Bubble sort |
| O(n log n) | ~1,000,000 | Merge sort |
| O(n) | ~100,000,000 | Single pass |
| O(log n) | Any | Binary search |
| O(1) | Any | Hash lookup |

## Algorithm Design Techniques

### 1. Divide and Conquer
- Merge Sort
- Quick Sort
- Binary Search
- Closest pair of points

### 2. Dynamic Programming
- Fibonacci
- Knapsack
- LCS
- Matrix chain multiplication

### 3. Greedy Algorithms
- Dijkstra's algorithm
- Huffman coding
- Activity selection
- Fractional knapsack

### 4. Backtracking
- N-Queens
- Sudoku solver
- Subset sum
- Graph coloring

### 5. Two Pointers
- Container with most water
- Three sum
- Remove duplicates
- Palindrome checking

### 6. Sliding Window
- Maximum sum subarray
- Longest substring
- Minimum window substring

## Common Patterns and Tricks

### Array Problems
- Two pointers for sorted arrays
- Sliding window for subarrays
- Hash map for frequency counting
- Sort first for many problems

### String Problems
- Two pointers for palindromes
- Hash map for anagrams
- DP for subsequences
- Trie for prefix problems

### Tree Problems
- Recursion is natural
- Level-order uses BFS
- Path problems use DFS
- BST uses binary search property

### Graph Problems
- DFS for cycles and paths
- BFS for shortest paths
- Union-Find for connectivity
- Topological sort for dependencies

## Optimization Tips

1. **Start with brute force**, then optimize
2. **Identify bottlenecks** with complexity analysis
3. **Look for repeated work** → memoization/DP
4. **Consider preprocessing** if multiple queries
5. **Use appropriate data structures**:
   - Hash table for O(1) lookup
   - Heap for top-k problems
   - Trie for string prefixes
   - Union-Find for connectivity

## Testing Strategies

1. **Edge cases**:
   - Empty input
   - Single element
   - Minimum/maximum values
   - Duplicates

2. **Normal cases**:
   - Small input
   - Medium input
   - Large input

3. **Special cases**:
   - All same elements
   - Sorted/reverse sorted
   - Negative numbers
   - Overflow scenarios

## Further Reading

- **Books**:
  - "Introduction to Algorithms" (CLRS)
  - "Algorithm Design Manual" by Skiena
  - "Algorithms" by Sedgewick and Wayne

- **Online Resources**:
  - LeetCode: Practice problems
  - GeeksforGeeks: Tutorials
  - Visualgo: Algorithm visualization
  - Big-O Cheat Sheet

- **Competitive Programming**:
  - Codeforces
  - HackerRank
  - TopCoder
  - AtCoder
