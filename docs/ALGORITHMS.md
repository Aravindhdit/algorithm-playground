# Algorithm Documentation

This document provides detailed information about each algorithm implemented in the Algorithm Playground.

## Table of Contents

1. [Sorting Algorithms](#sorting-algorithms)
2. [Searching Algorithms](#searching-algorithms)
3. [Graph Algorithms](#graph-algorithms)
4. [Dynamic Programming](#dynamic-programming)
5. [Tree Algorithms](#tree-algorithms)
6. [String Algorithms](#string-algorithms)

---

## Sorting Algorithms

### Quick Sort

**Description:** A divide-and-conquer algorithm that picks a pivot element and partitions the array around it.

**Complexity:**
- Time: O(n log n) average, O(n²) worst case
- Space: O(log n) due to recursion

**Best Used When:**
- Average performance is more important than worst-case
- In-place sorting is required
- Cache efficiency matters

**Implementation Details:**
- Uses last element as pivot
- Lomuto partition scheme
- Recursive implementation

---

### Merge Sort

**Description:** Divides array into two halves, recursively sorts them, and merges the results.

**Complexity:**
- Time: O(n log n) guaranteed
- Space: O(n) for auxiliary array

**Best Used When:**
- Guaranteed O(n log n) performance is needed
- Stability is required (preserves relative order)
- Working with linked lists

**Implementation Details:**
- Stable sorting algorithm
- Not in-place (requires extra space)
- Divide-and-conquer approach

---

### Heap Sort

**Description:** Builds a max heap and repeatedly extracts the maximum element.

**Complexity:**
- Time: O(n log n) guaranteed
- Space: O(1) - sorts in place

**Best Used When:**
- In-place sorting with guaranteed O(n log n) is needed
- Memory is limited

**Implementation Details:**
- Uses binary heap data structure
- Not stable
- In-place sorting

---

## Searching Algorithms

### Binary Search

**Description:** Efficiently searches a sorted array by repeatedly dividing the search interval in half.

**Complexity:**
- Time: O(log n)
- Space: O(1) iterative, O(log n) recursive

**Precondition:** Array must be sorted

**Best Used When:**
- Searching in sorted arrays
- Random access is available

---

### Linear Search

**Description:** Sequentially checks each element until a match is found.

**Complexity:**
- Time: O(n)
- Space: O(1)

**Best Used When:**
- Array is unsorted
- Array is very small
- Searching once (not worth sorting first)

---

### Jump Search

**Description:** Works on sorted arrays by jumping ahead by fixed steps.

**Complexity:**
- Time: O(√n)
- Space: O(1)

**Best Used When:**
- Array is sorted but binary search overhead is too high
- Backward jumping is expensive

**Optimal Jump Size:** √n

---

## Graph Algorithms

### Depth-First Search (DFS)

**Description:** Explores as deep as possible along each branch before backtracking.

**Complexity:**
- Time: O(V + E)
- Space: O(V)

**Applications:**
- Path finding
- Cycle detection
- Topological sorting
- Finding connected components

---

### Breadth-First Search (BFS)

**Description:** Explores level by level, visiting all neighbors before moving deeper.

**Complexity:**
- Time: O(V + E)
- Space: O(V)

**Applications:**
- Shortest path in unweighted graphs
- Level-order traversal
- Finding connected components

---

### Dijkstra's Algorithm

**Description:** Finds shortest paths from source to all other vertices in weighted graphs.

**Complexity:**
- Time: O(E log V) with priority queue
- Space: O(V)

**Limitation:** Does not work with negative edge weights

**Applications:**
- GPS navigation
- Network routing
- Social networks

---

### Topological Sort

**Description:** Linear ordering of vertices such that for every directed edge (u, v), u comes before v.

**Complexity:**
- Time: O(V + E)
- Space: O(V)

**Requirement:** Graph must be a Directed Acyclic Graph (DAG)

**Applications:**
- Task scheduling
- Build systems
- Course prerequisites

---

## Dynamic Programming

### Fibonacci Sequence

**Description:** Computes Fibonacci numbers using memoization to avoid redundant calculations.

**Complexity:**
- Time: O(n)
- Space: O(n) with memoization, O(1) optimized

**Classic DP Problem:** Demonstrates overlapping subproblems and optimal substructure.

---

### Longest Common Subsequence (LCS)

**Description:** Finds the longest subsequence common to two sequences.

**Complexity:**
- Time: O(m × n)
- Space: O(m × n)

**Applications:**
- Diff utilities
- DNA sequence analysis
- Version control

---

### 0/1 Knapsack

**Description:** Maximize value in a knapsack with limited capacity.

**Complexity:**
- Time: O(n × W)
- Space: O(n × W) or O(W) optimized

**Applications:**
- Resource allocation
- Budget optimization
- Cargo loading

---

### Coin Change

**Description:** Find minimum coins needed to make a given amount.

**Complexity:**
- Time: O(n × amount)
- Space: O(amount)

**Applications:**
- Vending machines
- Currency systems

---

### Longest Increasing Subsequence (LIS)

**Description:** Find the longest subsequence where elements are in increasing order.

**Complexity:**
- Time: O(n²) DP, O(n log n) optimized
- Space: O(n)

**Applications:**
- Stock price analysis
- Patience sorting

---

## Tree Algorithms

### Binary Search Tree (BST)

**Description:** Binary tree with ordered nodes (left < parent < right).

**Operations:**
- Insert: O(log n) average, O(n) worst
- Search: O(log n) average, O(n) worst
- Delete: O(log n) average, O(n) worst

**Traversals:**
- Inorder: Left-Root-Right (sorted order)
- Preorder: Root-Left-Right
- Postorder: Left-Right-Root

---

## String Algorithms

### KMP (Knuth-Morris-Pratt)

**Description:** Pattern matching using preprocessed pattern to avoid unnecessary comparisons.

**Complexity:**
- Time: O(n + m)
- Space: O(m)

**Key Feature:** Uses LPS (Longest Proper Prefix Suffix) array

**Applications:**
- Text editors
- DNA matching
- Plagiarism detection

---

### Rabin-Karp

**Description:** Uses rolling hash for pattern matching.

**Complexity:**
- Time: O(n + m) average, O(n × m) worst
- Space: O(1)

**Key Feature:** Efficient for multiple pattern searches

**Applications:**
- Plagiarism detection
- Multiple pattern search

---

## Performance Comparison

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
| Binary Search | O(1) | O(log n) | O(log n) | O(1) | Sorted |
| Linear Search | O(1) | O(n) | O(n) | O(1) | None |
| Jump Search | O(1) | O(√n) | O(√n) | O(1) | Sorted |

---

## Algorithm Selection Guide

### When to Use Each Sorting Algorithm

**Quick Sort:**
- General-purpose sorting
- Average case matters more than worst case
- In-place sorting needed

**Merge Sort:**
- Guaranteed O(n log n) required
- Stability needed
- Extra space available

**Heap Sort:**
- In-place + O(n log n) guaranteed
- Stability not required

**Insertion Sort:**
- Small arrays (< 10 elements)
- Nearly sorted data
- Online sorting (sorting as data arrives)

### When to Use Each Graph Algorithm

**DFS:**
- Path existence
- Cycle detection
- Topological sort

**BFS:**
- Shortest path (unweighted)
- Level-order processing
- Finding nearest neighbors

**Dijkstra:**
- Shortest path in weighted graphs
- Non-negative weights only

---

## Common Pitfalls and Best Practices

### Sorting
- Always check if data is nearly sorted before choosing algorithm
- Consider stability requirements
- Account for space constraints

### Searching
- Ensure array is sorted before binary search
- Consider preprocessing cost vs. search frequency

### Graphs
- Check for cycles before topological sort
- Remember Dijkstra doesn't work with negative weights
- Consider space-time tradeoffs for different representations

### Dynamic Programming
- Identify overlapping subproblems
- Define clear recurrence relations
- Consider space optimization opportunities

---

## References and Further Reading

- Introduction to Algorithms (CLRS)
- Algorithm Design Manual by Steven Skiena
- Competitive Programming by Steven Halim
- GeeksforGeeks, LeetCode for practice problems
