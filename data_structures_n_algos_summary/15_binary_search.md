# 15. Binary Search & Upper/Lower Bound Paradigms

Binary search is an efficiently optimized search algorithm that finds the position of a target value—or the optimal threshold across a monotonic answer range—in **$O(\log N)$** time by repeatedly dividing the search interval in half.

---

## Key Paradigms

### Paradigm 1: Search Space Reduction (Sorted Arrays)

While basic binary search checks for an exact match, finding the **first or last valid index** (as seen in the Spells and Potions problem) requires tracking a candidate variable and aggressively narrowing boundaries.

* **Condition (`left <= right`)**: Ensures every single element is checked, even when the search space shrinks down to a single element (`left == right`).
* **The "Crucial Fix" Variable (`firstValidIdx` / `candidate`)**: Instantly records a matching position but refuses to stop execution. It continues searching the remaining sub-array for an even better index.

### Paradigm 2: Binary Search on Answer (Parametric Search)

In many optimization problems ("find the minimum speed / capacity / days to achieve X"), you do **not** search an existing sorted array at all. Instead, you binary search over a **contiguous range of possible output values** `[minPossible, maxPossible]`.

* **Monotonic Feasibility (`isValid(mid)`)**: A helper function checks whether a candidate answer `mid` works. Because the feasibility produces a monotonic step pattern (`[false, false, ..., true, true, true]` for minimization, or `[true, true, ..., false, false]` for maximization), finding the minimum valid answer is structurally identical to **Template 2 (First Valid Index / Lower Bound)**.
* **Answer Space vs. Input Array Trap**: Never tighten the lower bound `min` using `Math.min(input)` unless the problem explicitly forbids smaller answers. The minimum possible **answer** (e.g., `speed = 1` in Koko Eating Bananas) is independent of the minimum element in the **input array** (e.g., smallest pile).
* **Over-Satisfying Counts as Valid**: When minimizing a threshold, both *exact* hits (`hours == h`) and *better-than-required* hits (`hours < h`) satisfy `isValid(mid)`. Always treat them together (`hours <= h`) so valid candidates are never discarded.
* **Complexity**: **$O(N \log R)$**, where $N$ is the cost of running `isValid(mid)` across the input and $R = \text{high} - \text{low}$ is the answer search range.

---

## The Standard Templates

### 1. Exact Match Search

Use this when you only care if a target exists in a sorted array and want its exact index.

```java
public int binarySearchExact(int[] arr, int target) {
    int left = 0;
    int right = arr.length - 1;

    while (left <= right) {
        int mid = left + (right - left) / 2;
        if (arr[mid] == target) {
            return mid; // Found exactly what we wanted
        } else if (arr[mid] < target) {
            left = mid + 1;
        } else {
            right = mid - 1;
        }
    }
    return -1; // Element not found
}
```

### 2. First Valid Index Search (Lower Bound / Success Threshold)

Use this when finding the **leftmost index** in a sorted array that satisfies a condition (e.g., minimum potion strength). Initializing to `arr.length` prevents out-of-bounds errors when 0 elements match.

```java
public int findFirstValidIndex(int[] arr, int conditionThreshold) {
    int left = 0;
    int right = arr.length - 1;
    int firstValidIdx = arr.length; // Default to length (handles "0 valid elements" case)

    while (left <= right) {
        int mid = left + (right - left) / 2;

        if (isValid(arr[mid], conditionThreshold)) {
            firstValidIdx = mid; // Track the lowest valid index seen so far
            right = mid - 1;     // Aggressively search left for a smaller valid index
        } else {
            left = mid + 1;      // Current element is invalid; seek right
        }
    }
    return firstValidIdx;
}
```

### 3. Binary Search on Answer (Minimization Template)

Use this when the input is unsorted (or doesn't contain the answer directly) and you need to find the **minimum feasible value** across an answer range `[min, max]` (e.g., LeetCode 875: Koko Eating Bananas).

```java
public int minEatingSpeed(int[] piles, int h) {
    // 1. Define the ANSWER range (NOT the min element of the input!)
    int min = 1;
    int max = 1;
    for (int pile : piles) {
        max = Math.max(max, pile);
    }

    int candidate = max;
    while (min <= max) {
        int mid = min + (max - min) / 2;

        // 2. Check monotonic feasibility: "on time OR early" both count as valid
        if (canFinishAtSpeed(mid, piles, h)) {
            candidate = mid; // Record valid candidate
            max = mid - 1;   // Aggressively try a smaller/slower answer
        } else {
            min = mid + 1;   // Too slow; must increase speed
        }
    }
    return candidate;
}

private boolean canFinishAtSpeed(int speed, int[] piles, int h) {
    long hours = 0; // Use long to prevent 32-bit overflow when summing hours
    for (int pile : piles) {
        hours += (pile + speed - 1) / speed; // Fast integer ceiling division
    }
    return hours <= h;
}
```

---

## Essential Math & Overflow Traps

### 1. The Midpoint Mathematical Trap (Integer Overflow)

*(Migrated from `computer_science_fundamentals.md`)*

In Java (and many other languages), a standard 32-bit `int` has a maximum value of **2,147,483,647** (which is $2^{31} - 1$). If an operation exceeds this limit, it **overflows** and wraps around into a negative number. This introduces hidden bugs when calculating midpoints.

#### The Problem

When searching through a massive array or a large search space, `left` and `right` can both be very large numbers.

Imagine a scenario where:

* `left = 1,500,000,000`
* `right = 2,000,000,000`

Both of these are valid, positive integers well under the maximum limit. However, look at what happens inside the standard `(left + right) / 2` calculation:

1. **The Addition Stage:** The code evaluates `left + right` first.
   $$1,500,000,000 + 2,000,000,000 = 3,500,000,000$$
2. **The Overflow:** Because $3,500,000,000$ is larger than $2,147,483,647$, the 32-bit integer capacity is breached. The bits wrap around, making the result a negative number: **$-794,967,296$**.
3. **The Division Stage:** The code then divides that wrapped value by 2:
   $$-794,967,296 / 2 = -397,483,648$$

Instead of finding a middle index around 1.75 billion, `mid` becomes a **negative number**, immediately crashing your program with an `ArrayIndexOutOfBoundsException`.

#### Why `left + (right - left) / 2` is Safe

This formula alters the order of operations to ensure the intermediate values never exceed the maximum value of `right`:

1. **The Subtraction Stage:** It calculates the distance between the boundaries first: `right - left`.
   $$2,000,000,000 - 1,500,000,000 = 500,000,000$$
2. **The Division Stage:** It halves that distance: `(right - left) / 2`.
   $$500,000,000 / 2 = 250,000,000$$
3. **The Addition Stage:** It adds that safe half-distance back onto `left`:
   $$1,500,000,000 + 250,000,000 = 1,750,000,000$$

Because you subtract before adding, the intermediate values stay bounded, keeping the math safe.

### 2. Fast Integer Ceiling Division

When calculating steps, batches, or hours in feasibility checks (`ceil(a / b)` for positive integers):

* **Formula**: `(a + b - 1) / b` (or `Math.ceilDiv(a, b)` in Java 18+).
* **Overflow Watchout**: If `a + b` can exceed `Integer.MAX_VALUE`, cast to `long` first: `(int) (((long) a + b - 1) / b)`.
* **Why avoid `Math.ceil((double) a / b)`**: Pure integer arithmetic avoids floating-point conversion overhead and precision loss on large `long` values.

---

## Key Takeaways for Debugging

* **Preventing Integer Overflow**: Always compute the middle index using `int mid = left + (right - left) / 2;` instead of `(left + right) / 2`.
* **Type Casting & Accumulators**: Cast products to `(long)` prior to comparison (e.g., `(long) spell * potion`), and use `long` accumulators when summing across large arrays (e.g., total hours in Koko Eating Bananas).
* **Answer Range vs. Input Bounds**: For Binary Search on Answer, set `min` to the smallest *theoretically valid answer* (e.g., `1`), not `Math.min(input)`.
* **Unify Valid Outcomes**: In minimization/maximization searches, never split "exact match" (`==`) and "better than needed" (`<` or `>`) into separate branches where one forgets to update `candidate`.
* **The Default State**: Initialize your tracker variable to a safe fallback (like `arr.length` for array index searches, or `max` for minimization on answer) to gracefully handle edge cases.

---

## Canonical Binary Search LeetCode Mappings

1. [LeetCode 704: Binary Search](https://leetcode.com) *(Exact Match)*
2. [LeetCode 35: Search Insert Position](https://leetcode.com) *(Lower Bound)*
3. [LeetCode 2300: Successful Pairs of Spells and Potions](https://leetcode.com) *(Lower Bound / Threshold)*
4. [LeetCode 875: Koko Eating Bananas](https://leetcode.com) *(Binary Search on Answer)*
5. [LeetCode 1011: Capacity To Ship Packages Within D Days](https://leetcode.com) *(Binary Search on Answer)*
6. [LeetCode 410: Split Array Largest Sum](https://leetcode.com) *(Binary Search on Answer)*
