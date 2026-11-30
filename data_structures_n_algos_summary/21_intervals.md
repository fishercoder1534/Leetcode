# 21. Intervals

### Overview
* **Intervals** problems involve manipulating ranges `[start, end]` on a 1D timeline (e.g., merging overlapping ranges, scheduling meetings, piercing intervals, or removing conflicts).
* Most interval problems run in **$O(N \log N)$** time (and **$O(\log N)$ to $O(N)$** auxiliary space for sorting) because ordering the intervals first establishes a predictable timeline invariant.
* **Core Components:**
  * **Sorting Strategy:** Decide whether to sort by **start time** (`Integer.compare(a[0], b[0])`) for merging/sweeping, or **end time** (`Integer.compare(a[1], b[1])`) for greedy maximization/piercing.
  * **Overlap Condition:** Two sorted intervals `prev` and `curr` (where `prev[0] <= curr[0]`) overlap if **`curr[0] < prev[1]`** (or **`curr[0] <= prev[1]`** when touching endpoints count as overlapping/pierced).
  * **Comparator Safety:** Always use `Integer.compare(a[0], b[0])` or `Comparator.comparingInt(a -> a[0])` instead of `a[0] - b[0]` to prevent integer overflow on extreme coordinates (e.g., `[-2^31, 2^31 - 1]` in LC 452).

---

### Pattern 1: Sort by Start Time (Merge & Intersect Windows)
* **Overview:** Sort intervals by start time so overlapping ranges become adjacent, then expand or shrink the active window in a single linear pass.
* **Core Components:**
  * **Sort:** Order ascending by `start` (`Integer.compare(a[0], b[0])`).
  * **Merge vs. Intersect Rule:**
    * **Union / Merge:** When `curr[0] <= lastMerged[1]`, expand the boundary using `Math.max(lastMerged[1], curr[1])`.
    * **Common Intersection (Caveat):** If finding a shared overlap while sorted by `start` (e.g., piercing balloons), you **must shrink** the active boundary using `Math.min(prevEnd, curr[1])` so a wide early interval (like `[0, 9]`) doesn't mask a narrower inner interval (like `[0, 6]`).
  * **Best Use Case:** Merging overlapping ranges (LeetCode 56) or inserting a new interval into a sorted list (LeetCode 57).

#### General Pattern
```java
public int[][] mergeIntervals(int[][] intervals) {
    if (intervals == null || intervals.length <= 1) {
        return intervals;
    }

    // 1. SORT: Order by start time ascending in O(N log N)
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

    List<int[]> merged = new ArrayList<>();
    merged.add(intervals[0]);

    // 2. SWEEP: Merge overlapping adjacent intervals in O(N)
    for (int i = 1; i < intervals.length; i++) {
        int[] prev = merged.get(merged.size() - 1);
        int[] curr = intervals[i];

        if (curr[0] <= prev[1]) {
            // Overlap: extend the end boundary to the furthest endpoint
            prev[1] = Math.max(prev[1], curr[1]);
        } else {
            // Disjoint: add as a new interval
            merged.add(curr);
        }
    }

    return merged.toArray(new int[merged.size()][]);
}
```

---

### Pattern 2: Sort by End Time (Greedy Non-Overlapping & Piercing)
* **Overview:** Based on **CLRS Theorem 16.1 (Activity Selection)**, greedily picking the interval with the **earliest finish time** leaves maximum timeline capacity for future intervals—and guarantees a single point at `prevEnd` pierces every overlapping interval without needing to shrink the window.
* **Core Components:**
  * **Sort:** Order ascending by `end` (`Integer.compare(a[1], b[1])`).
  * **Key Invariant:** Because every subsequent interval has `curr[1] >= prevEnd`, any interval with `curr[0] <= prevEnd` is guaranteed to contain `prevEnd` (`curr[0] <= prevEnd <= curr[1]`).
  * **Touching Boundary Nuance:**
    * **Touching allowed (`curr[0] >= prevEnd`):** Starts a new disjoint group when `curr[0] == prevEnd` (LeetCode 435, LeetCode 646).
    * **Touching counts as overlap (`curr[0] > prevEnd`):** Keeps the same group when `curr[0] == prevEnd` (LeetCode 452).
  * **Best Use Case:** Maximum non-overlapping intervals, minimum removals (LeetCode 435), or minimum arrows to burst balloons (LeetCode 452).

#### General Pattern
```java
public int maxDisjointGroups(int[][] intervals) {
    if (intervals == null || intervals.length == 0) {
        return 0;
    }

    // 1. SORT: Order by end time ascending (CLRS Theorem 16.1)
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

    int groups = 1;
    int prevEnd = intervals[0][1];

    // 2. GREEDY SCAN: Start a new group only when current interval is disjoint
    for (int i = 1; i < intervals.length; i++) {
        // Use '>' if touching endpoints share a group (LC 452: min arrows = groups)
        // Use '>=' if touching endpoints are separate groups (LC 435: min removals = n - groups)
        if (intervals[i][0] > prevEnd) {
            groups++;
            prevEnd = intervals[i][1];
        }
    }

    return groups;
}
```

---

### Pattern 3: Line Sweep / Min-Heap (Concurrent Intervals)
* **Overview:** Tracks how many intervals are active simultaneously at any point in time using either a Min-Heap of end times or boundary event sorting.
* **Core Components:**
  * **Min-Heap Approach:** Sort by start time, push end times into a `PriorityQueue`, and pop the earliest-ending interval when `curr[0] >= pq.peek()`. The heap's final size equals the peak overlap.
  * **Boundary Event Approach:** Split each `[start, end]` into `(start, +1)` and `(end, -1)` events, sort by time (processing `-1` before `+1` at ties), and track the running prefix sum.
  * **Best Use Case:** Minimum meeting rooms required (LeetCode 253), maximum CPU load, or calendar booking conflicts (LeetCode 729/731/732).

#### General Pattern
```java
public int minMeetingRooms(int[][] intervals) {
    if (intervals == null || intervals.length == 0) {
        return 0;
    }

    // 1. SORT: Order meetings by start time ascending
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

    // 2. MIN-HEAP: Track end times of currently active meetings
    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    minHeap.offer(intervals[0][1]);

    for (int i = 1; i < intervals.length; i++) {
        // Earliest ending meeting finishes before or when current meeting starts -> reuse room
        if (intervals[i][0] >= minHeap.peek()) {
            minHeap.poll();
        }
        minHeap.offer(intervals[i][1]);
    }

    return minHeap.size();
}
```

---

### Quick Reference: Choosing the Right Pattern

| Problem Goal | Sort By | New Group / Overlap Condition | Classic LeetCode Problems |
| :--- | :--- | :--- | :--- |
| **Combine overlapping ranges** | Start Time (`a[0]`) | Merge if `curr[0] <= prev[1]` (`Math.max`) | LC 56 (Merge), LC 57 (Insert), LC 986 (Intersections) |
| **Max compatible / Min removals** | End Time (`a[1]`) | New group if `curr[0] >= prevEnd` (`n - groups`) | LC 435 (Non-overlapping), LC 646 (Pair Chain) |
| **Min points to pierce all intervals** | End Time (`a[1]`) | New arrow if `curr[0] > prevEnd` (`groups`) | LC 452 (Minimum Arrows to Burst Balloons) |
| **Peak concurrency / Rooms needed** | Start Time + Min-Heap | Reuse if `curr[0] >= minHeap.peek()` | LC 253 (Meeting Rooms II), LC 1094 (Car Pooling) |
