# 13. Graph Breadth-First Search (BFS) & Shortest Path Paradigms

This repository section serves as a centralized reference for the **Graph Breadth-First Search (BFS)** paradigm, specifically focusing on variations like **Single-Source Shortest Path (Unweighted)**, **Grid Traversal**, and **Multi-Source BFS** approaches.

---

## Core Conceptual Framework

The Graph BFS pattern is used to explore graphs or 2D grids level-by-level from a starting state, guaranteeing the shortest path in unweighted graphs in $O(V + E)$ time complexity.

### Fundamental Mechanics

* **Level-by-Level Expansion (`Queue`):** Explores all neighbors at distance $d$ before moving to any node at distance $d + 1$, guaranteeing the first time a target is reached is via the shortest path.
* **Visited State Tracking (`visited`):** Prevents infinite loops in cyclic graphs and eliminates redundant queue insertions. **Crucial Rule:** Always mark a node as visited *at the moment it is offered to the queue*, not when it is polled.
* **Boundary & Constraint Filtering:** Validates grid bounds, obstacles, or state transitions before pushing neighbors into the queue.

---

## Strategy 1: Grid BFS / Unweighted Shortest Path

### Core Mechanics

* **The Queue / Frontier Concept:** You maintain a FIFO `Queue` storing coordinates `(row, col)` or node states representing the current search perimeter.
* **4-Directional / 8-Directional Movement:** Uses a compact direction array (e.g., `int[] dirs = {0, 1, 0, -1, 0}`) to cleanly iterate through adjacent cells without repetitive conditional blocks.
* **Early Exit Optimization:** Checking the goal condition (such as reaching a grid border or target node) *before* offering a neighbor to the queue saves an entire extra level of queue processing and returns `steps + 1` immediately.

### Concrete Example & Walkthrough

In a maze grid where you start at `entrance = [1, 2]` and seek the nearest border exit:

* `entrance` is offered to the queue and **immediately marked visited** (`visited[1][2] = true`).
* At `steps = 0`, we poll `[1, 2]` and inspect its 4 neighbors. Valid open cells (`.`) are marked visited and added to the queue.
* As soon as an unvisited valid neighbor lies on the outer boundary (`r == 0 || r == m - 1 || c == 0 || c == n - 1`), we return `steps + 1`.

### Implementation Blueprint

Whenever a problem asks for the **"shortest path"**, **"minimum steps"**, or **"nearest target"** in an unweighted graph or 2D grid, utilize this standardized tracking structure:

```java
int[] dirs = new int[]{0, 1, 0, -1, 0};

public int shortestPathBFS(char[][] grid, int[] start) {
    int m = grid.length;
    int n = grid[0].length;
    boolean[][] visited = new boolean[m][n];
    
    Queue<int[]> queue = new LinkedList<>();
    queue.offer(new int[]{start[0], start[1]});
    visited[start[0]][start[1]] = true; // Mark visited upon insertion
    
    int steps = 0;
    while (!queue.isEmpty()) {
        int size = queue.size();
        for (int i = 0; i < size; i++) {
            int[] cur = queue.poll();
            
            for (int d = 0; d < 4; d++) {
                int nextX = cur[0] + dirs[d];
                int nextY = cur[1] + dirs[d + 1];
                
                if (isValid(grid, nextX, nextY, visited)) {
                    if (isGoal(nextX, nextY, m, n)) {
                        return steps + 1;
                    }
                    visited[nextX][nextY] = true; // Mark visited BEFORE offering
                    queue.offer(new int[]{nextX, nextY});
                }
            }
        }
        steps++;
    }
    return -1;
}
```

### Representative Problems

1. [LeetCode 1926. Nearest Exit from Entrance in Maze](https://leetcode.com)
2. [LeetCode 1091. Shortest Path in Binary Matrix](https://leetcode.com)
3. [LeetCode 542. 01 Matrix](https://leetcode.com)
