# Contributing to Algorithm Playground

First off, thank you for considering contributing to Algorithm Playground! It's people like you that make this project a great learning resource.

## Code of Conduct

By participating in this project, you are expected to uphold professionalism and respect for all contributors.

## How Can I Contribute?

### Reporting Bugs

Before creating bug reports, please check existing issues to avoid duplicates. When creating a bug report, include:

- **Clear title and description**
- **Steps to reproduce** the behavior
- **Expected behavior**
- **Actual behavior**
- **Code samples** if applicable
- **Java version** and OS

### Suggesting Enhancements

Enhancement suggestions are tracked as GitHub issues. When creating an enhancement suggestion:

- **Use a clear and descriptive title**
- **Provide detailed description** of the suggested enhancement
- **Explain why this enhancement would be useful**
- **Provide examples** if possible

### Adding New Algorithms

We welcome implementations of new algorithms! When adding a new algorithm:

1. **Check if it already exists** in the codebase
2. **Follow the existing structure**:
   - Place in appropriate package (sorting, graphs, dp, etc.)
   - Include comprehensive documentation
   - Add complexity analysis
   - Provide use cases
3. **Write tests** for the algorithm
4. **Update README** if adding new category

## Code Style Guidelines

### Java Code Standards

1. **Naming Conventions**:
   - Classes: `PascalCase`
   - Methods: `camelCase`
   - Constants: `UPPER_SNAKE_CASE`
   - Variables: `camelCase`

2. **Documentation**:
   - Every class must have a Javadoc comment
   - Include algorithm description
   - Document time and space complexity
   - Provide use cases
   - Explain the approach

3. **Code Quality**:
   - Keep methods focused and small
   - Use meaningful variable names
   - Add comments for complex logic
   - Avoid magic numbers
   - Handle edge cases

### Example Template

```java
package com.playground.category;

/**
 * Algorithm Name
 * 
 * Brief description of what the algorithm does.
 * 
 * Time Complexity: O(?)
 * Space Complexity: O(?)
 * 
 * Use Cases:
 *   - Use case 1
 *   - Use case 2
 * 
 * @author Your Name
 * @version 1.0
 */
public class AlgorithmName {
    
    /**
     * Main method description
     * 
     * @param input description
     * @return description
     */
    public ReturnType methodName(InputType input) {
        // Implementation
    }
}
```

## Testing Guidelines

1. **Write tests for all public methods**
2. **Test edge cases**:
   - Empty inputs
   - Null inputs
   - Single elements
   - Large inputs
3. **Use descriptive test names**
4. **Follow AAA pattern** (Arrange, Act, Assert)

## Pull Request Process

1. **Fork the repository** and create your branch from `main`
2. **Make your changes** following the style guidelines
3. **Add tests** for new functionality
4. **Update documentation** as needed
5. **Ensure all tests pass**: `mvn test`
6. **Commit with clear messages**:
   ```
   Add BellmanFord shortest path algorithm
   
   - Implements Bellman-Ford algorithm for weighted graphs
   - Handles negative edge weights
   - Detects negative cycles
   - Includes comprehensive tests
   ```
7. **Submit pull request** with:
   - Clear title
   - Description of changes
   - Related issue numbers
   - Screenshots (if UI changes)

## Project Structure

```
algorithm-playground/
├── src/
│   ├── main/java/com/playground/
│   │   ├── graphs/          # Graph algorithms
│   │   ├── sorting/         # Sorting algorithms
│   │   ├── dp/              # Dynamic programming
│   │   ├── searching/       # Search algorithms
│   │   ├── datastructures/  # Data structures
│   │   ├── strings/         # String algorithms
│   │   └── utils/           # Utility classes
│   └── test/java/           # Test files
├── docs/                    # Additional documentation
├── examples/                # Usage examples
└── README.md
```

## Priorities for Contributions

We're especially interested in:

1. **More dynamic programming problems**:
   - Matrix chain multiplication
   - Rod cutting
   - Palindrome partitioning

2. **Advanced graph algorithms**:
   - Bellman-Ford
   - Floyd-Warshall
   - A* search
   - Network flow algorithms

3. **String algorithms**:
   - KMP pattern matching
   - Rabin-Karp
   - Suffix arrays

4. **Data structures**:
   - AVL trees
   - Red-Black trees
   - Segment trees
   - Fenwick trees

## Questions?

Feel free to open an issue with the question label.

## Recognition

Contributors will be recognized in the README and commit history.

Thank you for contributing to Algorithm Playground! 🎯
