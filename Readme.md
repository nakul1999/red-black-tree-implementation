# Red-Black Tree Implementation in Java

## Overview
This project implements a **Red-Black Tree (RBT)** from scratch in Java.  
A Red-Black Tree is a self-balancing Binary Search Tree that guarantees **O(log n)** time complexity for insertion, deletion, and search operations.

The implementation follows standard CLRS rules and ensures all Red-Black properties are maintained using rotations and recolouring.

---

## Features

- Generic implementation: `RedBlackTree<K, V>`
- Supports:
    - Insert
    - Delete
    - Search
    - Contains
    - Minimum / Maximum
    - In-order traversal (sorted output)
- Self-balancing using:
    - Left rotation
    - Right rotation
    - Insert fix-up cases
    - Delete fix-up cases
- NIL sentinel node to simplify edge handling
- Tree validation method to verify correctness

---

## Red-Black Tree Properties

1. Every node is either RED or BLACK
2. Root is always BLACK
3. All NIL leaves are BLACK
4. Red nodes cannot have red children
5. Every path from a node to its descendant NIL nodes has the same number of black nodes

---

## Time Complexity

| Operation | Time Complexity |
|----------|----------------|
| Search   | O(log n)       |
| Insert   | O(log n)       |
| Delete   | O(log n)       |
| Minimum/Maximum | O(log n) |

---

## Performance Testing

Performance was evaluated using:
- `System.nanoTime()` for time measurement
- Java Runtime memory analysis

### Test sizes:
- 10,000 elements
- 50,000 elements
- 100,000 elements

Metrics measured:
- Insertion time
- Search time
- Deletion time
- Memory usage

---
## Performance Testing Results

The Red-Black Tree implementation was evaluated using three different input sizes to analyse scalability and performance behaviour.
The operations measured include insertion, search, and deletion, along with memory usage.

### Test Results Summary

#### n = 10,000

- Insertion Time: 7.232 ms
- Search Time: 2.286 ms
- Deletion Time: 2.592 ms
- Memory Used: 1.065 MB
- Average Insert Time: 0.000723 ms/op
- Average Search Time: 0.000229 ms/op
- Average Delete Time: 0.000259 ms/op
- Tree Empty After Delete: True

---

#### n = 50,000

- Insertion Time: 25.844 ms
- Search Time: 5.230 ms
- Deletion Time: 3.791 ms
- Memory Used: 5.426 MB
- Average Insert Time: 0.000517 ms/op
- Average Search Time: 0.000105 ms/op
- Average Delete Time: 0.000076 ms/op
- Tree Empty After Delete: True

---

#### n = 100,000

- Insertion Time: 26.833 ms
- Search Time: 10.232 ms
- Deletion Time: 12.475 ms
- Memory Used: 10.678 MB
- Average Insert Time: 0.000268 ms/op
- Average Search Time: 0.000102 ms/op
- Average Delete Time: 0.000125 ms/op
- Tree Empty After Delete: True

---

## Observations

- The results demonstrate that all operations scale approximately logarithmically with input size.
- Even at 100,000 elements, insertion and search operations remain efficient, confirming the O(log n) complexity of Red-Black Trees.
- Memory usage increases linearly with the number of nodes, as expected.
- Deletion is slightly more expensive than search due to fix-up operations, but still remains efficient.

---


## AI Tools Used

The following Generative AI tools were used during development:

- ChatGPT (GPT-5.3)
- GitHub Copilot
- Claude

### Usage included:
- Understanding Red-Black Tree theory (CLRS cases)
- Designing rotation and fix-up logic
- Generating boilerplate code
- Debugging ClassCastException and pointer issues
- Suggesting performance testing structure

All AI-generated outputs were reviewed, modified, and validated manually.

---

## Key Design Decisions

- Use of **NIL sentinel node** instead of null references
- Generic implementation using `Comparable<K>`
- Separation of concerns between:
    - Core operations
    - Fix-up logic
    - Utility functions
- Validation method to ensure Red-Black properties after operations

---

## Files Included

- `RedBlackTree.java` → Core implementation
- `Main.java` → Interactive testing
- `RedBlackTreeTest.java` → Unit Tests
- `RedBlackTreePerformanceTest.java` → Performance evaluation
- `README.md` → Project documentation

---

## Author
Nakul Agrawal