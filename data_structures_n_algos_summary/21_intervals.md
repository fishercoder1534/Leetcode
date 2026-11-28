# 21. Intervals

### Overview
* **Intervals** problems involve manipulating ranges `[start, end]` on a 1D timeline (e.g., merging overlapping ranges, scheduling meetings, or removing conflicts).
* Most interval problems run in **$O(N \log N)$** time because sorting the intervals first establishes a predictable order along the timeline.
* **Core Components:**
    * **Sorting Strategy:** Decide whether to sort by **start time** (`a[0] - b[0]`) for merging/sweeping, or **end time** (`a[1] - b[1]`) for greedy maximization/removal.
    * **Overlap Condition:** Two sorted intervals `prev` and `curr` (where `prev[0] <= curr[0]`) overlap if **`curr[0] < prev[1]`** (or `<=` when touching endpoints count as overlapping).
    * **Comparator Safety:** Use `Integer.compare(a[0], b[0])` instead of `a[0] - b[0]` to prevent integer overflow on large negative/positive coordinates.

---

### Pattern 1: Sort by Start Time (Merge & Insert Intervals)
* **Overview:** Sort intervals by start time so overlapping ranges become adjacent, then merge them in a single linear pass.
* **Core Components:**
    * **Sort:** Order ascending by `start` (`Integer.compare(a[0], b[0])`).
    * **Merge Rule:** If `curr[0] <= lastMerged[1]`, extend the end boundary: `lastMerged[1] = Math.max(lastMerged[1], curr[1])`.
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

### Pattern 2: Sort by End Time (Greedy Non-Overlapping / Scheduling)
* **Overview:** Based on **CLRS Theorem 16.1 (Activity Selection)**, greedily picking the interval with the **earliest finish time** leaves maximum room on the timeline for remaining intervals.
* **Core Components:**
    * **Sort:** Order ascending by `end` (`Integer.compare(a[1], b[1])`).
    * **Greedy Choice:** Keep track of `prevEnd`. Whenever `curr[0] >= prevEnd`, keep `curr` and update `prevEnd = curr[1]`; otherwise, discard `curr` as a conflict.
    * **Best Use Case:** Finding maximum non-overlapping intervals, minimum removals to eliminate overlaps (LeetCode 435), or minimum arrows to burst balloons (LeetCode 452).

#### General Pattern
```java
public int eraseOverlapIntervals(int[][] intervals) {
    if (intervals == null || intervals.length <= 1) {
        return 0;
    }

    // 1. SORT: Order by end time ascending (CLRS Theorem 16.1)
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

    int kept = 1;
    int prevEnd = intervals[0][1];

    // 2. GREEDY SCAN: Keep intervals that start on or after prevEnd
    for (int i = 1; i < intervals.length; i++) {
        if (intervals[i][0] >= prevEnd) {
            kept++;
            prevEnd = intervals[i][1];
        }
    }

    // Total intervals minus max compatible intervals = min removals
    return intervals.length - kept;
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

| Problem Goal | Sort By | Key Condition | Classic LeetCode Problems |
| :--- | :--- | :--- | :--- |
| **Combine overlapping ranges** | Start Time (`a[0]`) | `curr[0] <= prev[1]` | LC 56 (Merge), LC 57 (Insert), LC 986 (Intersections) |
| **Max compatible / Min removals** | End Time (`a[1]`) | `curr[0] >= prevEnd` | LC 435 (Non-overlapping), LC 452 (Balloons) |
| **Peak concurrency / Rooms needed** | Start Time + Min-Heap | `curr[0] >= minHeap.peek()` | LC 253 (Meeting Rooms II), LC 1094 (Car Pooling) |
