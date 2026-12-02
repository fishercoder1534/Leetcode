# 17. Dynamic Programming - 1D

This repository section serves as a centralized reference for **1D Dynamic Programming (DP)** paradigms, specifically focusing on structural variations like **Bottom-Up Tabulation (Iterative)**, **Top-Down Memoization (Recursive)**, **State/Space Optimization** techniques, and common recurrence patterns like **Non-Adjacent Selection**.

---

## Core Conceptual Framework

The Dynamic Programming pattern is used to solve complex problems by breaking them down into simpler, overlapping subproblems. It optimizes exponential time complexities down to polynomial or linear time by caching redundant computations.

### Fundamental Mechanics

* **Overlapping Subproblems (`cache`)**: The problem can be broken down into smaller subproblems which are reused multiple times.
* **Optimal Substructure (`recurrence`)**: The optimal solution to the global problem can be constructed efficiently from the optimal solutions of its subproblems.
* **State Definition (`dp[i]`)**: The precise formulation of what an entry or state represents (e.g., "the minimum cost to reach index `i`").

---

## Strategy 1: Bottom-Up Dynamic Programming (Tabulation)

### Core Mechanics
* **Direction**: Iterates from the smallest base cases up to the target state.
* **Data Structure**: Uses an array or table (`dp[]`) to store the results of all subproblems sequentially.

### Implementation Blueprint

```java
public int solveBottomUp(int[] input) {
    int n = input.length;
    if (n == 0) return 0;

    // 1. Initialize the DP table matching the state dimensions
    int[] dp = new int[n];

    // 2. Define and seed Base Cases
    dp[0] = input[0];
    if (n > 1) {
        dp[1] = Math.max(input[0], input[1]); // Example condition
    }

    // 3. Iteratively fill the table using the recurrence relation
    for (int i = 2; i < n; i++) {
        // Example: dp[i] = current_value + optimal(previous_states)
        dp[i] = input[i] + Math.max(dp[i - 1], dp[i - 2]);
    }

    // 4. Return the final objective state
    return dp[n - 1];
}
```

---

## Strategy 2: Top-Down Dynamic Programming (Memoization)

### Core Mechanics
* **Direction**: Starts at the global target state and recursively breaks it down, solving top-to-bottom.
* **Data Structure**: Uses a hash map or array (`memo[]`) initialized with default empty values (e.g., `-1`) to short-circuit repeated execution branches.

### Implementation Blueprint

```java
class Solution {
    private int[] memo;

    public int solveTopDown(int[] input) {
        int n = input.length;
        this.memo = new int[n];
        // Initialize memoization table with an unvisited marker
        Arrays.fill(memo, -1);
        
        return dfs(input, n - 1);
    }

    private int dfs(int[] input, int i) {
        // 1. Base Cases
        if (i < 0) return 0;
        if (i == 0) return input[0];

        // 2. Look up cache to short-circuit overlapping paths
        if (memo[i] != -1) {
            return memo[i];
        }

        // 3. Compute the state using the recurrence relation recursively
        int choice1 = dfs(input, i - 1);
        int choice2 = dfs(input, i - 2);
        
        memo[i] = input[i] + Math.max(choice1, choice2);
        return memo[i];
    }
}
```

---

## Strategy 3: Space-Optimized Dynamic Programming

### Core Mechanics
* **Sliding Window of States**: When a state `dp[i]` only relies on a fixed number of preceding states (e.g., `dp[i-1]` and `dp[i-2]`), the full table can be replaced by scalar trackers to compress space complexity from $O(N)$ down to $O(1)$.

### Implementation Blueprint

```java
public int solveSpaceOptimized(int[] input) {
    int n = input.length;
    if (n == 0) return 0;
    if (n == 1) return input[0];

    // Track only the required past states
    int first = input[0];
    int second = Math.max(input[0], input[1]);

    for (int i = 2; i < n; i++) {
        // Calculate the current state from previous states
        int current = input[i] + Math.max(first, second);
        
        // Shift variables forward
        first = second;
        second = current;
    }

    return second;
}
```

---

## Core Paradigm: Non-Adjacent Selection ("Pick or Skip")

### Core Mechanics
* **Problem Archetype**: Maximize or minimize an aggregate score across a linear sequence where selecting an element (`i`) imposes a cooldown or forbids selecting its immediate neighbor (`i - 1`).
* **State Definition**: `dp[i]` represents the optimal valid score obtainable from the prefix subarray `0...i` (note that `dp[i]` does **not** force element `i` to be chosen).
* **Recurrence Relation**: At every step `i`, evaluate two mutually exclusive choices:
    1. **Pick `i`**: Gain `nums[i]` plus the best valid result ending at `i - 2` (`prev1 + nums[i]`).
    2. **Skip `i`**: Carry forward the best valid result ending at `i - 1` (`prev2`).
       $$\text{dp}[i] = \max(\text{dp}[i - 2] + \text{nums}[i],\; \text{dp}[i - 1])$$
* **Complexity**: $O(N)$ Time | $O(1)$ Auxiliary Space using two rolling state variables (`prev1` for `i - 2`, `prev2` for `i - 1`) seeded from the base cases.

### Implementation Blueprint (LeetCode 198: House Robber)

```java
public int rob(int[] nums) {
    if (nums == null || nums.length == 0) {
        return 0;
    }
    if (nums.length == 1) {
        return nums[0];
    }
    int prev1 = nums[0];
    int prev2 = Math.max(nums[0], nums[1]);
    for (int i = 2; i < nums.length; i++) {
        int curr = Math.max(prev1 + nums[i], prev2);
        prev1 = prev2;
        prev2 = curr;
    }
    return Math.max(prev1, prev2);
}
```

## Core Paradigm: Combinatorial Counting & State-Transition Tiling

### Core Mechanics
* **Problem Archetype**: Count the total number of distinct ways ($\sum$) to construct or tile a sequence of length `n` using fixed-size blocks or valid state transitions, typically under a large prime modulo (`1_000_000_007`).
* **Boundary-State Decomposition**: When pieces interlock across step boundaries, decompose index `i` into distinct frontier profiles (e.g., `full[i]` where the boundary is flush, and `partial[i]` where one cell protrudes by 1 unit).
* **Recurrence Compression**: Coupled state equations can often be algebraically reduced into a single higher-order 1D linear recurrence:
  $$\text{dp}[i] = 2 \cdot \text{dp}[i - 1] + \text{dp}[i - 3]$$
    * $2 \cdot \text{dp}[i - 1]$: Extensions from flush boundaries (`i - 1`) via a vertical tile or paired symmetric trominoes.
    * $+\;\text{dp}[i - 3]$: Interlocking asymmetric configurations spanning 3 units that cannot be split at `i - 1` or `i - 2`.

<details>
<summary><b>Algebraic Derivation: Collapsing <code>full[i]</code> & <code>partial[i]</code></b></summary>

1. **Coupled System** (combining symmetric top/bottom overhangs into `partial[i]`):
    * $\text{full}[i] = \text{full}[i - 1] + \text{full}[i - 2] + 2 \cdot \text{partial}[i - 1]$
    * $\text{partial}[i] = \text{full}[i - 2] + \text{partial}[i - 1] \implies \text{partial}[i - 1] - \text{partial}[i - 2] = \text{full}[i - 3]$
2. **Subtract $\text{full}[i - 1]$ from $\text{full}[i]$**:
   $$\text{full}[i] - \text{full}[i - 1] = \text{full}[i - 1] - \text{full}[i - 3] + 2(\text{partial}[i - 1] - \text{partial}[i - 2])$$
3. **Substitute $\text{partial}[i - 1] - \text{partial}[i - 2] = \text{full}[i - 3]$**:
   $$\text{full}[i] - \text{full}[i - 1] = \text{full}[i - 1] - \text{full}[i - 3] + 2 \cdot \text{full}[i - 3]$$
   $$\text{dp}[i] = 2 \cdot \text{dp}[i - 1] + \text{dp}[i - 3]$$
</details>

* **Overflow & Space Optimization**: Use `long` for intermediate multiplications and additions before applying `% mod` to prevent integer overflow.

### Implementation Blueprint (LeetCode 790: Domino and Tromino Tiling)

```java
public int numTilings(int n) {
    final int mod = 1_000_000_007;
    if (n <= 2) {
        return n;
    }
    long[] dp = new long[n + 1];
    dp[0] = 1;
    dp[1] = 1;
    dp[2] = 2;
    for (int i = 3; i <= n; i++) {
        dp[i] = (dp[i - 1] * 2 + dp[i - 3]) % mod;
    }
    return (int) dp[n];
}
```

> **Note:** Since `dp[i]` only depends on `dp[i - 1]` and `dp[i - 3]`, this can be further optimized from $O(N)$ space down to $O(1)$ space by replacing the `dp` array with three rolling variables.


---

## Canonical 1D LeetCode Mappings

1. [LeetCode 70: Climbing Stairs](https://leetcode.com)
2. [LeetCode 746: Min Cost Climbing Stairs](https://leetcode.com)
3. [LeetCode 198: House Robber](https://leetcode.com)
4. [LeetCode 1137: N-th Tribonacci Number](https://leetcode.com)
5. [LeetCode 790: Domino and Tromino Tiling](https://leetcode.com)
