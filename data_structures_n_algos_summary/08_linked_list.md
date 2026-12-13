# 08. Linked List

This section covers core Linked List paradigms—including **Sentinel (Dummy) Node Normalization**, **Fast & Slow Pointers**, **In-Place Reversal**, and **Multi-Chain Partitioning & Re-linking**—to manipulate node connections in $O(n)$ time and $O(1)$ auxiliary space.

---

## Part I: Sentinel (Dummy) Node Normalization

### Core Mechanics
When list mutations (insertions, deletions, or merges) can alter the `head` of the list, we prepend a temporary `dummy` node pointing to `head`. This eliminates special-case null checks for the head node, allowing uniform pointer rewiring across every position before returning `dummy.next`.

### Case A: Sorted List Merging / Structural Edits (Merge Two Sorted Lists)
Used when building or filtering a list where the resulting first node is unknown beforehand.

```java
// Standard Linked List Template: Dummy Node Normalization
public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
    // 1. Initialize dummy anchor and moving tail pointer
    ListNode dummy = new ListNode(-1);
    ListNode tail = dummy;

    // 2. Compare and attach nodes uniformly without head edge cases
    while (list1 != null && list2 != null) {
        if (list1.val <= list2.val) {
            tail.next = list1;
            list1 = list1.next;
        } else {
            tail.next = list2;
            list2 = list2.next;
        }
        tail = tail.next;
    }

    // 3. Attach remaining non-null suffix
    tail.next = (list1 != null) ? list1 : list2;

    // 4. Return true head, discarding the sentinel
    return dummy.next;
}
```

---

## Part II: In-Place Pointer Reversal

### Core Mechanics
When reversing links without extra memory, we track three sliding references (`prev`, `curr`, `nextTemp`). Before severing `curr.next` to point backward to `prev`, we cache `curr.next` so traversal is not lost, then shift the window forward.

### Case A: Full or Sublist Reversal (Reverse Linked List)
Used when inverting link direction across an entire list or a bounded segment $[left, right]$.

```java
// Standard Linked List Template: Iterative Three-Pointer Reversal
public ListNode reverseList(ListNode head) {
    // 1. Initialize trailing boundary and current traversal pointer
    ListNode prev = null;
    ListNode curr = head;

    // 2. Reverse links one node at a time
    while (curr != null) {
        // Save forward reference before breaking the link
        ListNode nextTemp = curr.next;

        // Flip pointer backward
        curr.next = prev;

        // Advance both pointers
        prev = curr;
        curr = nextTemp;
    }

    // 3. 'prev' settles on the new head of the reversed list
    return prev;
}
```

---

## Part III: Fast & Slow Pointers (Tortoise & Hare)

### Core Mechanics
By advancing `slow` by 1 step and `fast` by 2 steps per iteration, we achieve a $2:1$ speed differential. This allows us to locate the exact midpoint in a single pass, detect cycles via pointer collision, or maintain a fixed $k$-node gap.

### Case A: Midpoint Splitting & Cycle Detection (Middle of the Linked List)
Used when finding the center node (e.g., to bisect a list for palindrome checks or reordering) or verifying whether a cycle exists.

```java
// Standard Linked List Template: Fast & Slow Midpoint Discovery
public ListNode middleNode(ListNode head) {
    // 1. Initialize both pointers at the start
    ListNode slow = head;
    ListNode fast = head;

    // 2. Advance until 'fast' reaches the end (returns second middle on even lengths)
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }

    // 3. 'slow' is positioned at the midpoint
    return slow;
}
```

---

## Part IV: Multi-Chain Partitioning & Re-linking

### Core Mechanics
When reorganizing a singly linked list in-place ($O(1)$ space) based on node positions or values without allocating new nodes, we maintain separate tail pointers (`chainA`, `chainB`) and preserve an anchor to the secondary chain's head (`chainBHead`). As we traverse, we rewire `.next` pointers into distinct sub-chains before concatenating them at the end.

### Case A: Alternating Index Partitioning (Odd Even Linked List)
Used when splitting a list into two interleaved sub-lists based on parity/position while preserving relative order within each group.

```java
// Standard Linked List Partitioning Template: Alternating Sub-chain Rewiring
public ListNode oddEvenList(ListNode head) {
    // 1. Guard clause: empty or single-node list requires no rewiring
    if (head == null || head.next == null) {
        return head;
    }

    // 2. Initialize chain tails and preserve the secondary chain's head anchor
    ListNode odd = head;
    ListNode even = head.next;
    ListNode evenHead = even;

    // 3. Leapfrog pointers until the leading pointer reaches the end
    // Because 'even' is always ahead of 'odd', checking 'even' bounds is sufficient
    while (even != null && even.next != null) {
        odd.next = odd.next.next;
        odd = odd.next;

        even.next = even.next.next;
        even = even.next;
    }

    // 4. Concatenate: attach the head of the second chain to the tail of the first
    odd.next = evenHead;

    return head;
}
```

### Case B: Predicate / Value-Based Partitioning (Partition List)
Used when separating nodes into two order-preserving chains based on a condition (e.g., `node.val < x`).

```java
// Standard Linked List Partitioning Template: Condition-Based Two-Chain Split
public ListNode partition(ListNode head, int x) {
    // 1. Create dummy anchors and moving tails for both partitions
    ListNode beforeHead = new ListNode(0);
    ListNode before = beforeHead;
    ListNode afterHead = new ListNode(0);
    ListNode after = afterHead;

    // 2. Route each node into its respective chain
    while (head != null) {
        if (head.val < x) {
            before.next = head;
            before = before.next;
        } else {
            after.next = head;
            after = after.next;
        }
        head = head.next;
    }

    // 3. Sever trailing link on the second chain to prevent accidental cycles
    after.next = null;

    // 4. Concatenate both chains
    before.next = afterHead.next;

    return beforeHead.next;
}
```
