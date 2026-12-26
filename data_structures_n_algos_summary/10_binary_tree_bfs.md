# 10. Binary Tree - BFS (Level-Order Traversal)

### Overview
* **Breadth-First Search (BFS)** explores a binary tree layer by layer, visiting all nodes at the current depth before moving down to the next level.
* Commonly used for finding shortest paths in unweighted trees, level-by-level serialization, calculating level averages/sums, and extracting boundary views (e.g., left/right side views).
* In Java, `ArrayDeque<>` is preferred over `LinkedList<>` for the FIFO queue due to better cache locality, lower memory overhead, and faster $O(1)$ operations.
* **Core Components**:
    * **Root Initialization**: Guard against a `null` root upfront, then seed the queue with `root` to start at depth `0`.
    * **Snapshot Level Size**: Capture `int levelSize = queue.size();` *before* the inner `for` loop so newly added children are processed in the next level rather than the current one.
    * **Positional Filtering / Aggregation**: Use the loop index `i` (e.g., `i == 0` for leftmost, `i == levelSize - 1` for rightmost) or a level accumulator to process nodes within the current layer.
    * **Child Enqueueing**: Push non-null `curr.left` and `curr.right` children into the queue to stage the next depth layer.

### General Pattern

```java
// Pattern: Binary Tree Level-Order Traversal / Boundary View (e.g., LeetCode 199 - Binary Tree Right Side View)
public List<Integer> levelOrderPattern(TreeNode root) {
    List<Integer> result = new ArrayList<>();
    if (root == null) {
        return result;
    }

    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);

    while (!queue.isEmpty()) {
        // 1. Snapshot: Freeze the number of nodes belonging to the current depth
        int levelSize = queue.size();

        for (int i = 0; i < levelSize; i++) {
            TreeNode curr = queue.poll();

            // 2. Process: Capture boundary nodes (e.g., i == levelSize - 1 for right view) or aggregate level values
            if (i == levelSize - 1) {
                result.add(curr.val);
            }

            // 3. Expand: Enqueue non-null children for the next depth level
            if (curr.left != null) {
                queue.offer(curr.left);
            }
            if (curr.right != null) {
                queue.offer(curr.right);
            }
        }
    }

    return result;
}
```
