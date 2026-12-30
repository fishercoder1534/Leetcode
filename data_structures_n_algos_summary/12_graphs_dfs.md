# 12. Graphs - DFS

### Overview

* **Depth-First Search (DFS)** on graphs starts at an arbitrary node and explores as far as possible along each branch before backtracking.
* Because general graphs can contain cycles or multiple connected components, tracking visited nodes is essential to prevent infinite loops.
* **Core Components:**
  * **Base Case:** The condition under which recursion stops (e.g., out-of-bounds grid cell, already visited node, or target reached).
  * **Visited State:** Tracking mechanism (`Set<T>` or `boolean[]` / `boolean[][]`) to prevent infinite loops in graphs with cycles.
  * **Recurrence Relation:** Iterating over adjacent vertices in an adjacency list or 4/8-directional neighbors in a matrix grid.

---

### Adjacency List Representation

#### 1. Integer Nodes (`0` to `n - 1`)
When given an edge list `int[][] edges` for \(n\) vertices:

```java
List<List<Integer>> adj = new ArrayList<>();
for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
for (int[] edge : edges) {
    adj.get(edge[0]).add(edge[1]);
    adj.get(edge[1]).add(edge[0]); // Omit for directed graphs
}
```

#### 2. String / Arbitrary Nodes with Weights (Ratio / Conversion Graphs)
When nodes are strings or non-contiguous IDs and edges carry directional weights (e.g., \(u / v = w \implies v / u = 1 / w\)):

```java
Map<String, Map<String, Double>> graph = new HashMap<>();
for (int i = 0; i < equations.size(); i++) {
    String u = equations.get(i).get(0);
    String v = equations.get(i).get(1);
    double w = values[i];

    graph.computeIfAbsent(u, k -> new HashMap<>()).put(v, w);
    graph.computeIfAbsent(v, k -> new HashMap<>()).put(u, 1.0 / w);
}
```

---

### General Graph DFS Patterns

#### 1. Exhaustive Traversal / Backtracking Pattern
Used when exploring an entire connected component or enumerating all valid paths:

```text
void dfs(Node node, State state, ResultContainer result) {
    if (isBaseCase(node)) {
        if (isGoalReached(state)) {
            result.add(new Solution(state));
        }
        return;
    }

    // Process current node context or add to visited tracking
    visited.add(node);

    for (Node neighbor : node.getNeighbors()) {
        if (!visited.contains(neighbor)) {
            // 1. CHOOSE & EXPLORE
            dfs(neighbor, state, result); 
            
            // 2. BACKTRACK (If tracking a specific global path state)
            // state.undo(choice);
        }
    }
    
    // Optional: remove node from current path tracking on the way back up
    // visited.remove(node);
}
```

#### 2. Path-Accumulation Search with Early Exit
Used when finding *any* path between `curr` and `target` while accumulating edge weights (e.g., products or sums) along the recursion stack:

```java
double dfs(String curr, String target, double accValue, Map<String, Map<String, Double>> graph, Set<String> visited) {
    if (!graph.containsKey(curr) || !graph.containsKey(target)) {
        return -1.0;
    }
    if (curr.equals(target)) {
        return accValue;
    }

    visited.add(curr);
    for (Map.Entry<String, Double> neighbor : graph.get(curr).entrySet()) {
        String nextNode = neighbor.getKey();
        if (!visited.contains(nextNode)) {
            // Accumulate edge weight along the path (multiply or add)
            double res = dfs(nextNode, target, accValue * neighbor.getValue(), graph, visited);
            if (res != -1.0) {
                return res; // Early exit once target is reached
            }
        }
    }

    return -1.0; // Target unreachable from this branch
}
```

* **Note on `visited`:** Because we only need *any* valid path (and consistent ratio graphs have identical products across all paths between two nodes), we do **not** remove `curr` from `visited` upon backtracking—avoiding redundant re-exploration of dead-end subgraphs.

### 3. Reachability / Connected Component Traversal (Integer Nodes)

Used when determining whether a target is reachable from a start node, checking if all nodes can be visited (e.g., LeetCode 841), or counting connected components (e.g., LeetCode 547) on an adjacency list (`List<List<Integer>>`).

#### Recursive DFS
```java
void dfs(int node, List<List<Integer>> adj, boolean[] visited) {
    visited[node] = true;
    for (int neighbor : adj.get(node)) {
        if (!visited[neighbor]) {
            dfs(neighbor, adj, visited);
        }
    }
}
```

#### Iterative DFS (Explicit Stack)
Useful when recursion depth might risk a `StackOverflowError` on large, deep graphs ($V \ge 10^4$).

```java
int dfsIterative(int start, List<List<Integer>> adj) {
    Deque<Integer> stack = new ArrayDeque<>();
    boolean[] visited = new boolean[adj.size()];
    
    stack.push(start);
    visited[start] = true;
    int visitedCount = 1;

    while (!stack.isEmpty()) {
        int curr = stack.pop();
        for (int neighbor : adj.get(curr)) {
            if (!visited[neighbor]) {
                visited[neighbor] = true;
                visitedCount++;
                stack.push(neighbor);
            }
        }
    }
    return visitedCount; // Compare with adj.size() for full reachability
}
```

* **Complexity:** **$O(V + E)$** time and **$O(V)$** space for `visited` and the recursion/explicit stack.


---

### Related Graph & Grid DFS Problems

1. [LeetCode 2658. Maximum Number of Fish in a Grid](https://leetcode.com/problems/maximum-number-of-fish-in-a-grid/)
2. [LeetCode 841. Keys and Rooms](https://leetcode.com/problems/keys-and-rooms/)
3. [LeetCode 547. Number of Provinces](https://leetcode.com/problems/number-of-provinces/)
4. [LeetCode 399. Evaluate Division](https://leetcode.com/problems/evaluate-division/description/)
