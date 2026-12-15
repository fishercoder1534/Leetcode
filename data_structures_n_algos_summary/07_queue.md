# 07. Queue

### Overview
* **Queue** is a linear data structure that follows the **FIFO (First-In, First-Out)** principle, processing elements in the exact order they arrive.
* It is commonly used for **sliding time windows**, **level-order traversal (BFS)**, **task scheduling**, and **stream buffering**.
* In Java, `ArrayDeque<T>` is the preferred implementation over `LinkedList<T>` due to better cache locality, lower memory overhead, and amortized O(1) operations at both ends.
* **Core Components:**
    * **Enqueue (`offer` / `addLast`):** Appends a new element to the **tail** of the queue in O(1) amortized time.
    * **Dequeue (`poll` / `removeFirst`):** Removes and returns the oldest element from the **head** of the queue in O(1) time.
    * **Peek (`peek` / `peekFirst`):** Inspects the front element without removing it in O(1) time.
    * **Window Eviction:** Continuously `poll()` stale elements from the head while a boundary condition is violated, keeping only valid active elements.

### General Pattern

```java
// Pattern: Sliding Window / Stream Processing using ArrayDeque
class WindowProcessor {
    private Deque<Integer> queue;

    public WindowProcessor() {
        queue = new ArrayDeque<>();
    }

    public int process(int val, int windowSize) {
        // 1. Enqueue: Add new incoming element to the tail
        queue.offer(val);

        // 2. Evict: Remove outdated elements from the head that fall outside the valid range
        int lowerBound = val - windowSize;
        while (!queue.isEmpty() && queue.peek() < lowerBound) {
            queue.poll();
        }

        // 3. Query: Return current valid window count or front element
        return queue.size();
    }
}
```

### Alternative Pattern: Level-Order Traversal (BFS)
* **Overview:** When traversing trees or graphs layer by layer, a queue tracks nodes at the current depth before advancing to the next level.
* **Core Components:**
    * **Snapshot Level Size:** Capture `int size = queue.size()` before iterating so newly added child nodes are processed in the next level rather than the current one.

```java
public List<List<Integer>> levelOrder(TreeNode root) {
    List<List<Integer>> result = new ArrayList<>();
    if (root == null) return result;

    Deque<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);

    while (!queue.isEmpty()) {
        int levelSize = queue.size(); // Freeze size for current level
        List<Integer> currentLevel = new ArrayList<>();

        for (int i = 0; i < levelSize; i++) {
            TreeNode node = queue.poll();
            currentLevel.add(node.val);

            if (node.left != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);
        }
        result.add(currentLevel);
    }
    return result;
}
```

### Alternative Pattern: Circular Simulation / Multi-Queue Duel
* **Overview:** When multiple competing groups take turns in a repeating cycle (`0` to `n - 1`) and eliminate each other across rounds, separate queues track each group's active turn order.
* **Core Components:**
  * **Separate FIFO Queues:** Partition initial indices (`0` to `n - 1`) into one queue per group so each queue stays sorted by arrival/turn time.
  * **Turn Resolution (`frontA < frontB`):** Poll the head of each queue; the smaller index acts first and eliminates the larger index.
  * **Cycle Advancement (`index + n`):** Re-enqueue the winner with `index + n` (where `n` is the initial total size) to schedule them for the next round without mutating an array or tracking round boundaries.

```java
// Pattern: Multi-Queue Circular Turn Simulation (e.g., LeetCode 649 - Dota2 Senate)
public String simulateCircularDuel(String sequence) {
    int n = sequence.length();
    Deque<Integer> groupA = new ArrayDeque<>();
    Deque<Integer> groupB = new ArrayDeque<>();

    // 1. Partition initial turn indices into separate queues
    for (int i = 0; i < n; i++) {
        if (sequence.charAt(i) == 'R') {
            groupA.offerLast(i);
        } else {
            groupB.offerLast(i);
        }
    }

    // 2. Compare earliest active turns and re-queue the winner for the next cycle (+ n)
    while (!groupA.isEmpty() && !groupB.isEmpty()) {
        int turnA = groupA.pollFirst();
        int turnB = groupB.pollFirst();

        if (turnA < turnB) {
            groupA.offerLast(turnA + n);
        } else {
            groupB.offerLast(turnB + n);
        }
    }

    // 3. Return the surviving group
    return groupA.isEmpty() ? "Dire" : "Radiant";
}
```



### Java `Deque` API Cheat Sheet (Queue vs. Stack)
| Role | Recommended Declaration | Why |
|---|---|---|
| **Queue (FIFO)** | `Deque<T> q = new ArrayDeque<>();` *(or `Queue<T>`)* | Faster and lighter than `LinkedList` (`Deque<T>` exposes `*First()` / `*Last()`) |
| **Stack (LIFO)** | `Deque<T> s = new ArrayDeque<>();` | Replaces legacy `Stack<T>` (which is synchronized and slow) |

* **Best Practice (Zero Confusion):** Always use explicit **`*First()`** and **`*Last()`** methods (`offerLast`, `pollFirst`, `peekFirst`, etc.) instead of shorthand methods (`add`, `pop`, `push`, `offer`).
* **Why `offer*` / `poll*` / `peek*`:** They safely return `false` or `null` on full/empty deques, whereas `add*` / `remove*` / `get*` throw exceptions (`IllegalStateException` / `NoSuchElementException`).
* **Declaration Tip:** Always declare as `Deque<T> dq = new ArrayDeque<>();` (`Queue<T>` hides `*First()`/`*Last()` and `push()`/`pop()`).


```text
HEAD (First)                                      TAIL (Last)
  ├── offerFirst(e) / push(e)  [Stack insert]       ├── offerLast(e) / offer(e) / add(e)    [Queue insert]
  ├── pollFirst() / poll()     [Queue remove]       ├── pollLast()                          [Back remove]
  ├── removeFirst() / pop()    [Stack remove]       └── peekLast()                          [Inspect tail]
  └── peekFirst() / peek()     [Inspect head]
```

| Pattern | Insert | Remove | Inspect |
|---|---|---|---|
| **Queue (FIFO)** *(Recommended)* | `offerLast(e)` | `pollFirst()` | `peekFirst()` |
| **Stack (LIFO — at Head)** | `offerFirst(e)` | `pollFirst()` | `peekFirst()` |
| **Stack (LIFO — at Tail)** *(Great for Monotonic)* | `offerLast(e)` | `pollLast()` | `peekLast()` |

| Shorthand Method | Explicit Equivalent | End Affected | On Empty / Full |
|---|---|---|---|
| `offer(e)` | `offerLast(e)` | **Tail** | Returns `false` if full |
| `add(e)` | `addLast(e)` | **Tail** | Throws `IllegalStateException` if full |
| `push(e)` | `addFirst(e)` | **Head** | Throws `IllegalStateException` if full |
| `poll()` | `pollFirst()` | **Head** | Returns `null` if empty |
| `pop()` | `removeFirst()` | **Head** | Throws `NoSuchElementException` if empty |
| `peek()` | `peekFirst()` | **Head** | Returns `null` if empty |

