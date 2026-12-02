# Heaps & Priority Queues

* Finding the Kth largest or smallest element.

* Top K frequent elements.

* Priority-based scheduling.

* Merging sorted arrays.

* Efficiently finding minimum and maximum values.

### 2. Min Heap

In a Min Heap, every parent is smaller than or equal to its children.

``` 
        10
       /  \
      20   30
     / \
    40  50

```

The smallest element is always at the root.

Important: A Min Heap does NOT mean the entire tree is sorted.

### 3. Max Heap
In a Max Heap, every parent is greater than or equal to its children.

```
        50
       /  \
      40   30
     / \
    10  20
```
The largest element is always at the root.

### 4. Heap vs BST
You already know BSTs from Days 19–20.


| Property | Balanced BST | Min Heap |
| :--- | :--- | :--- |
| **Root Element** | Any valid value within the tree's range | Always the **minimum** value |
| **Ordering Rule** | Left child < Parent < Right child | Parent &le; Children (No left/right order) |
| **Searching** | O(log n) | O(n) |
| **Find Minimum** | O(log n) | O(1) |
| **Insert** | O(log n) | O(log n) |


### 6. Array representation of a heap
A heap is a complete binary tree, so we can store it efficiently in an array without needing left and right pointers.