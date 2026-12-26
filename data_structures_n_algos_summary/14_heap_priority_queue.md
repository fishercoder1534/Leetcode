# 14. Heap / Priority Queue

### Overview
* Denotes a tree-based data structure (typically implemented as a binary heap) that maintains a partial ordering, ensuring the element with the highest or lowest priority is always at the root.
* It is commonly used for **Top-K elements**, **merging K sorted streams**, **scheduling / task prioritization**, and **graph shortest-path algorithms (e.g., Dijkstra's)**.
* In Java, `PriorityQueue` defaults to a **Min-Heap** (smallest element at the head). Use a custom comparator such as `(a, b) -> Integer.compare(b, a)` or `Collections.reverseOrder()` to create a **Max-Heap**.
* Core Components:
    * **Enqueue (`offer` / `add`)**: Inserts an element and bubbles it up to restore the heap invariant in $O(\log N)$ time.
    * **Dequeue (`poll` / `remove`)**: Removes and returns the root element, then bubbles down to restore the heap invariant in $O(\log N)$ time.
    * **Peek (`peek`)**: Inspects the root element without removing it in $O(1)$ time.
    * **Heapify**: Building a heap from an unsorted collection of $N$ elements takes $O(N)$ time, while inserting $N$ elements sequentially takes $O(N \log N)$ time.

### General Pattern (Max-Heap for K-th Largest)

```java
// Pattern: Heap-based Top-K Selection (Max-Heap)
public int findKthLargest(int[] nums, int k) {
    // 1. Initialize a Max-Heap using a custom comparator
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
    
    // 2. Populate the heap with all elements: O(N log N)
    for (int num : nums) {
        maxHeap.offer(num);
    }
    
    // 3. Evict the top (k - 1) largest elements: O(K log N)
    while (k-- > 1) {
        maxHeap.poll();
    }
    
    // 4. Query: The root now holds the K-th largest element
    return maxHeap.peek();
}
```

### Alternative Pattern: Bounded Min-Heap (Space-Optimized Top-K)
* **Overview**: Instead of storing all $N$ elements in a Max-Heap ($O(N)$ space), maintain a **Min-Heap of fixed capacity $K$** ($O(K)$ space). By continuously evicting the smallest element whenever the heap exceeds size $K$, only the $K$ largest elements remain, with the $K$-th largest sitting at the root.
* **Core Components**:
    * **Bounded Capacity (`heap.size() > k`)**: Evicts the minimum element at the root in $O(\log K)$ time whenever size exceeds $K$, improving overall time complexity to $O(N \log K)$.

```java
public int findKthLargestMinHeap(int[] nums, int k) {
    // 1. Default PriorityQueue in Java is a Min-Heap
    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    
    // 2. Maintain a sliding pool of the K largest elements seen so far: O(N log K)
    for (int num : nums) {
        minHeap.offer(num);
        if (minHeap.size() > k) {
            minHeap.poll(); // Evict the smallest candidate
        }
    }
    
    // 3. Query: The smallest of the top K elements is the K-th largest overall
    return minHeap.peek();
}
```
