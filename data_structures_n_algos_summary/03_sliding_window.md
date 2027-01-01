# 03. Sliding Window & Window-Tracking Paradigms

This repository section serves as a centralized reference for the **Sliding Window paradigm**, specifically focusing on variations like the **Dynamic Sliding Window**, **Two-Pointer / Window-Tracking** techniques, and **Fixed-Size Window** approaches.

---

## Core Conceptual Framework

The sliding window pattern is used to perform required operations on a specific window size of a given array or string, reducing the time complexity from $O(N^2)$ to $O(N)$.

### Fundamental Mechanics

* **Window Expansion (`right++`)**: Progressively includes new elements into the current state tracking subproblem.
* **Window Contraction (`left++`)**: Shrinks the window boundaries from the left when specific constraints or validation conditions are violated.
* **Hard Barriers**: Invalid or out-of-bounds elements that break structural properties, forcing the window size to reset completely.

## Strategy Selection: Pointer Snap vs. Monotonic Queue vs. Step-by-Step Contraction

| Dimension | Strategy 1: Pointer Snap (Hard Barriers) | Strategy 2: Monotonic Queue (Min/Max Variance) | Strategy 3: Step-by-Step Contraction (Budgeted) |
| :--- | :--- | :--- | :--- |
| **Violation Tolerance** | **Zero tolerance ($K = 0$):** A single invalid element breaks the entire subarray. | **Range-bounded ($K$ variance):** The spread between the window's max and min must stay within a limit ($\max - \min \le K$). | **Bounded tolerance ($K \ge 1$):** Up to $K$ violations, characters, or sum units are allowed inside `[left...right]`. |
| **Pointer Movement** | `left` jumps directly past the invalid element (`left = right + 1` or `windowSize = 0`). | `left` advances incrementally (`while (max - min > limit) { left++; }`) until the range spread is valid again. | `left` advances incrementally (`while (invalid) { left++; }`) until the budget is restored. |
| **State Tracking & Reset** | **Scalar reset:** Full reset of tracking counters (`windowSize = 0`). | **Dual monotonic deques:** Maintain `maxDeque` & `minDeque` of indices; evict out-of-bounds indices (`peekFirst() < left`) as `left` moves. | **Scalar / Map rollback:** Partially undo the contribution of `nums[left]` (decrement count/sum) as it exits the window. |
| **Why Mixing Fails** | Jumping `left` when $K \ge 1$ discards valid elements between the first and second violations. | Using a simple scalar `max`/`min` instead of deques fails because you cannot recover the *second* highest/lowest value when the current extremum exits `left`. | Using a `while` loop when $K = 0$ works, but adds unnecessary state tracking over a simple reset. |
| **Trigger Phrases** | *"Strictly increasing"*, *"no zeroes allowed"*, *"product strictly less than..."* (with 0s) | *"Absolute difference between any two elements $\le$ limit"*, *"max minus min $\le K$"*, *"continuous subarrays"* | *"At most $K$ flips/deletions"*, *"longest substring with at most $K$ distinct"*, *"subarray sum $\le$ target"* |


---

## Strategy 1: Dynamic Window / Window-Tracking

### Core Mechanics

* **The Sliding Window / Two-Pointer Concept:** You maintain an active window `[left...right]`.
    * **Hard Barriers**: When you hit an out-of-bounds or invalid element, it acts as a hard barrier.
    * **Pointer Snap**: This barrier forces the `left` pointer to jump immediately past it, shrinking your window to a size of `0` and resetting your active streak.
* **The "Number of Subarrays Ending at i" Counting Template:** A ubiquitous template used across competitive programming for counting contiguous structures.

> **The Rule of Thumb:** Every time you extend a valid window of size `K` by 1 new element, you exactly introduce `K` new subarrays that end at that new element.

### Concrete Example & Walkthrough

If your active valid window is `[2, 4]` and you introduce `3`:

* The window expands to `[2, 4, 3]` (New Length $K = 3$).
* The new valid subarrays ending strictly at `3` are exactly equal to the new length: `[3]`, `[4, 3]`, and `[2, 4, 3]`.

### Implementation Blueprint

Whenever a problem asks to **"Count subarrays satisfying condition X"**, utilize this standardized tracking structure:

```java
int count = 0;
int windowSize = 0;

for (int right = 0; right < n; right++) {
    if (conditionMet(arr[right])) {
        windowSize++;
        count += windowSize;
    } else {
        windowSize = 0; // Reset condition broken
    }
}
```

1. [LeetCode 713: Subarray Product Less Than K](https://leetcode.com/problems/subarray-product-less-than-k/description/)
2. [LeetCode 2444: Count Subarrays With Fixed Bounds](https://leetcode.com/problems/count-subarrays-with-fixed-bounds/description/)
3. [LeetCode 2110: Number of Smooth Descent Periods of a Stock](https://leetcode.com/problems/number-of-smooth-descent-periods-of-a-stock/description/)

---

## Strategy 2: Monotonic Queue Window Tracking (Min/Max Variance Framework)

The framework is a powerful **Monotonic Sliding Window Framework for Dynamic Range Problems** designed to handle scenarios where the relationship between the absolute maximum and absolute minimum inside a shifting frame must satisfy a critical range criterion (e.g., $\max - \min \le K$ or $\max - \min \ge K$).

### Core Structural Breakdown

1. **Tracking Extrema via Monotonic Pairs**
   When a window shifts, elements leave from the left. A simple scalar variable tracking a single `currentMax` or `currentMin` cannot identify what the *second* highest or lowest element is once the top candidate gets evicted.

* **Decreasing Deque:** Stores candidate *maximum* indices. Elements are kept strictly in a descending order of values from front to back.
* **Increasing Deque:** Stores candidate *minimum* indices. Elements are kept strictly in an ascending order of values from front to back.

2. **Index-First Storage Strategy**
   Storing **array indices** instead of values is what unlocks $O(1)$ window boundary checks. By comparing the index at the head of the deque to your current `left` pointer (`deque.peekFirst() < left`), you can instantly evict stale values that are no longer part of the sliding window layout grid.

3. **Linearized Time Complexity ($O(n)$)**
   Even though there are nested loops (`while` loops inside the main `for` loop), **every single element index is pushed to and popped from each deque at most once** across the entire lifecycle. This avoids recalculating ranges repeatedly, transforming an engineering problem from $O(n^2)$ down to a predictable linear $O(n)$ roadmap.

### Implementation Blueprint

This blueprint generalizes the pattern for any structural optimization problem (counting substrings/subarrays, evaluating boundary ranges, or finding maximum length frames) constrained by window variance thresholds:

```java
public long solveWindowVariance(int[] nums, int limit) {
    Deque<Integer> maxDeque = new ArrayDeque<>(); // Keeps highest values at head
    Deque<Integer> minDeque = new ArrayDeque<>(); // Keeps lowest values at head
    long totalValidStructures = 0;
    int left = 0;

    for (int right = 0; right < nums.length; right++) {
        // 1. Maintain Monotonic Decreasing Order (Max Tracker)
        while (!maxDeque.isEmpty() && nums[maxDeque.peekLast()] <= nums[right]) {
            maxDeque.pollLast();
        }
        maxDeque.addLast(right);

        // 2. Maintain Monotonic Increasing Order (Min Tracker)
        while (!minDeque.isEmpty() && nums[minDeque.peekLast()] >= nums[right]) {
            minDeque.pollLast();
        }
        minDeque.addLast(right);

        // 3. Contract the window when your custom condition is broken
        // Change this condition depending on the problem variant
        while (nums[maxDeque.peekFirst()] - nums[minDeque.peekFirst()] > limit) {
            left++;

            // Cleanup out-of-bounds indices from the front of both queues
            if (maxDeque.peekFirst() < left) {
                maxDeque.pollFirst();
            }
            if (minDeque.peekFirst() < left) {
                minDeque.pollFirst();
            }
        }

        // 4. Calculate structures (e.g., counting subarrays, maximizing length)
        // Variant A (Count total valid subarrays): totalValidStructures += (right - left + 1);
        // Variant B (Track max length window): totalValidStructures = Math.max(totalValidStructures, right - left + 1);
        totalValidStructures += (right - left + 1);
    }
    return totalValidStructures;
}
```

### Common Abstract Variations

By tweaking steps 3 and 4 of the generalized blueprint, you can instantly solve multiple classic optimization challenges:

* **Variant A: Longest Subarray with Constraint**
    * *Adjustment:* Instead of adding `right - left + 1` to a counter, use `maxLength = Math.max(maxLength, right - left + 1)`.
* **Variant B: Shortest Subarray Breaking Constraint**
    * *Adjustment:* Invert the loop contraction mechanism to minimize the frame whenever the target conditions are hit.

1. [LeetCode 2762: Continuous Subarrays](https://leetcode.com/problems/continuous-subarrays/description/)
2. [LeetCode 1438: Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit](https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/description/)

---

## Strategy 3: Variable-Size Window Contraction (Constraint-Bounded Framework)

This framework handles dynamic windows where elements are not hard barriers, but rather **budget- or frequency-constrained** (e.g., at most $K$ flips, at most $K$ distinct characters, or target sum thresholds). Instead of resetting the window to `0`, you continuously expand `right` and use an inner `while` loop to advance `left` until the window becomes valid again.

### Core Mechanics

* **Continuous Right Expansion (`right++`)**: Every element enters the window once, updating a running state variable (e.g., `zeros`, `windowSum`, or a frequency map).
* **Conditional Left Contraction (`while (invalid)`)**: As soon as a constraint is breached, shrink the window from `left`—undoing the contribution of `nums[left]`—until the invariant is restored.
* **Amortized $O(N)$ Time Complexity**: Even with a nested `while` loop inside the `for` loop, `left` only moves forward. Each element is added at most once and removed at most once ($2N$ operations total).
* **Implicit Length Calculation**: Because the window `[left, right]` is guaranteed valid after the `while` loop finishes, its exact size is always `right - left + 1`—avoid separate counters for "valid items" that can fall out of sync.

### Implementation Blueprint

Whenever a problem asks for the **longest/shortest contiguous subarray** or **number of subarrays** subject to a budget or frequency constraint, use this standardized four-step template:

```java
public int variableSlidingWindow(int[] nums, int k) {
    int maxLength = 0;
    int left = 0;
    int constraintState = 0; // e.g., zeros count, window sum, or distinct count

    for (int right = 0; right < nums.length; right++) {
        // 1. Expand: Add nums[right] to the window state
        if (nums[right] == 0) {
            constraintState++;
        }

        // 2. Contract: Shrink from left until the window constraint is valid again
        while (constraintState > k) {
            if (nums[left] == 0) {
                constraintState--;
            }
            left++;
        }

        // 3. Update Result: Window [left, right] is guaranteed valid here
        maxLength = Math.max(maxLength, right - left + 1);
    }

    return maxLength;
}
```

## Common Abstract Variations

By tweaking steps 2 and 3 of the blueprint above, you can cover the entire family of variable-size window problems:

* **Variant A: Subarray Counting (At Most $K$)**
    * *Adjustment:* Instead of `Math.max(maxLength, right - left + 1)`, accumulate `totalSubarrays += (right - left + 1)` (every subarray ending at `right` and starting anywhere from `left` to `right` is valid).
* **Variant B: Shortest Subarray Meeting a Target (Minimum Length)**
    * *Adjustment:* Invert the `while` condition so it shrinks while the window IS valid (`while (windowSum >= target)`), updating `minLength = Math.min(minLength, right - left + 1)` inside the `while` loop before advancing `left++`.
* **Variant C: Mandatory Element Deletion (Remove $K$ Elements)**
    * *Adjustment:* Use the standard $K = 1$ contraction blueprint, but exclude the deleted element from the window size: `maxLength = Math.max(maxLength, right - left)` instead of `right - left + 1`. Because deletion is mandatory, `right - left` automatically handles both cases—removing the single `0` inside the window, or forcing the removal of one `1` when the window contains all `1`s.

1. [LeetCode 1004: Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/description/)
2. [LeetCode 3: Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/description/)
3. [LeetCode 209: Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/description/) *(Variant B)*
4. [LeetCode 2302: Count Subarrays With Score Less Than K](https://leetcode.com/problems/count-subarrays-with-score-less-than-k/description/) *(Variant A)*
5. [LeetCode 1493: Longest Subarray of 1's After Deleting One Element](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/description/) *(Variant C)*




