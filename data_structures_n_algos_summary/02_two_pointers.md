# 02. Two Pointers

This section covers the Two Pointers paradigm—including **Opposite-End Convergence**, **Same-Direction (Fast/Slow)**, and **Dual-Sequence Traversal**—to reduce $O(n^2)$ brute-force pair searches into $O(n)$ linear scans.

---

## Part I: Opposite-End Convergence (Greedy Pruning)

### Core Mechanics
When optimizing a pair `(left, right)` across an array where width/distance decreases as pointers move inward, we greedily advance the pointer that **bottlenecks** the current state. Moving the non-bottlenecking pointer can never produce a better result because width shrinks while the limiting boundary stays fixed or worsens.

### Case A: Boundary-Limited Optimization (Container With Most Water)
Used when the objective depends on both the distance `(right - left)` and the weaker of two endpoints.

```java
// Standard Opposite-End Convergence Template (LeetCode 11: Container With Most Water)
public int maxArea(int[] height) {
    int max = 0;
    int left = 0;
    int right = height.length - 1;

    // 1. Loop until pointers meet (all valid pairs evaluated or pruned)
    while (left < right) {
        // 2. Evaluate current state bounded by the limiting pointer
        int width = right - left;
        int currentArea = Math.min(height[left], height[right]) * width;
        max = Math.max(max, currentArea);

        // 3. Greedy Pruning: Discard the bottlenecking boundary
        // Keeping the shorter line can never yield a larger area as width shrinks
        if (height[left] < height[right]) {
            left++;
        } else {
            right--;
        }
    }

    return max;
}
```

### Key Invariant & Complexity
* **Search Space Pruning:** Advancing the pointer at the smaller height eliminates $O(n)$ suboptimal pairs in a single $O(1)$ step.
* **Time Complexity:** $O(n)$ — each index is visited at most once.
* **Space Complexity:** $O(1)$ — only constant pointer variables are maintained.
