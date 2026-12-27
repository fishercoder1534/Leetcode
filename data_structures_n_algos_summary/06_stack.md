# 06. Stack & Nested Decoding Paradigms

This repository section serves as a centralized reference for the **Stack paradigm** using Java's `Deque` interface (`ArrayDeque`), specifically focusing on LIFO (Last-In, First-Out) state tracking, nested structure parsing, and expression evaluation.

---

## Core Conceptual Framework

The stack pattern is used to defer processing of outer contexts while resolving inner, nested subproblems, preserving exact reverse-chronological order without recursion overhead.

### Fundamental Mechanics (Explicit `Deque` Operations)

* **Append to Tail (`offerLast`):** Defers current context, operands, or opening delimiters onto the top (tail) of the stack when entering a nested scope or accumulating tokens.
* **Inspect Tail (`peekLast`):** Inspects the most recent unresolved element or boundary delimiter at the tail without mutating stack state.
* **Remove from Tail (`pollLast`):** Resolves and unwinds the inner scope from the tail once a closing delimiter or trigger condition is encountered, merging the evaluated result back into the parent context.
* **Drain from Head (`pollFirst`):** Consumes remaining top-level elements from the head in FIFO order once all nested scopes are resolved.

---

## Strategy 1: Nested Context & Delimiter Parsing (Token Stack)

### Core Mechanics

* **Multi-Character Tokenization:** Consecutive characters of the same type (e.g., multi-digit integers or contiguous substrings) are grouped into single logical tokens before calling `offerLast()` on a `Deque<String> stack`.
* **Boundary Anchors:** Opening delimiters (such as `[` or `(`) act as hard stopping markers in `stack` so `pollLast()` unwinding stops precisely at the current nesting depth.
* **Reverse-Order Reconstruction:** Because calling `pollLast()` inside a nested scope yields elements in reverse order, prepending (`sb.insert(0, ...)`) restores the original left-to-right sequence before applying multipliers or operators.
* **Final Flattening:** Once the input stream is exhausted, remaining top-level tokens are drained from head to tail via `pollFirst()` to assemble the final output.

### Concrete Example & Walkthrough

Given an encoded nested string `3[a2[bc]]`:

1. **Accumulate & Append Outer Scope (`offerLast`):**
    * Tokenize `"3"` → `stack.offerLast("3")`.
    * Encounter `'['` → `stack.offerLast("[")` as a scope boundary.
    * Tokenize `"a"` → `stack.offerLast("a")`.
    * Tokenize `"2"` → `stack.offerLast("2")`.
    * Encounter `'['` → `stack.offerLast("[")` as an inner boundary.
    * Tokenize `"bc"` → `stack.offerLast("bc")`.
    * Stack state (head → tail): `["3", "[", "a", "2", "[", "bc"]`

2. **Trigger Unwinding on `']'` (`peekLast` + `pollLast` — Inner Scope):**
    * Loop `stack.pollLast()` while `!stack.peekLast().equals("[")`: extracts `"bc"`.
    * `stack.pollLast()` to discard `"["`, then `stack.pollLast()` to extract multiplier `"2"`.
    * Expand `"bc"` × 2 → `"bcbc"`, then `stack.offerLast("bcbc")`.
    * Stack state: `["3", "[", "a", "bcbc"]`

3. **Trigger Unwinding on `']'` (`peekLast` + `pollLast` — Outer Scope):**
    * Loop `stack.pollLast()` while `!stack.peekLast().equals("[")`: extracts `"bcbc"`, then `"a"` → reconstructed as `"abcbc"`.
    * `stack.pollLast()` to discard `"["`, then `stack.pollLast()` to extract multiplier `"3"`.
    * Expand `"abcbc"` × 3 → `"abcbcabcbcabcbc"`, then `stack.offerLast("abcbcabcbcabcbc")`.

4. **Drain Final Result (`pollFirst`):**
    * Drain stack from head (`stack.pollFirst()`) → `"abcbcabcbcabcbc"`.

### Generalized Java Template

```java
public String parseNestedStructure(String s) {
    Deque<String> stack = new ArrayDeque<>();
    StringBuilder sb = new StringBuilder();

    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);

        if (c == '[') {
            // 1. Append opening delimiter to tail as a scope boundary
            stack.offerLast("[");
        } else if (Character.isDigit(c)) {
            // 2. Group multi-digit numbers into a single token
            sb.setLength(0);
            while (i < s.length() && Character.isDigit(s.charAt(i))) {
                sb.append(s.charAt(i++));
            }
            i--; // Adjust index for outer loop increment
            stack.offerLast(sb.toString());
        } else if (Character.isLetter(c)) {
            // 3. Group contiguous characters into a single string token
            sb.setLength(0);
            while (i < s.length() && Character.isLetter(s.charAt(i))) {
                sb.append(s.charAt(i++));
            }
            i--;
            stack.offerLast(sb.toString());
        } else if (c == ']') {
            // 4. Unwind current scope from tail until matching opening delimiter
            sb.setLength(0);
            while (!stack.isEmpty() && !stack.peekLast().equals("[")) {
                sb.insert(0, stack.pollLast());
            }
            stack.pollLast(); // Remove '[' boundary from tail

            // 5. Remove preceding modifier/count from tail and apply transformation
            int count = Integer.parseInt(stack.pollLast());
            String repeated = sb.toString().repeat(count);
            stack.offerLast(repeated);
        }
    }

    // 6. Drain remaining top-level tokens from head in FIFO order
    sb.setLength(0);
    while (!stack.isEmpty()) {
        sb.append(stack.pollFirst());
    }
    return sb.toString();
}
```

### Complexity & Trade-offs

* **Time Complexity:** \(\mathcal{O}(N + M)\), where \(N\) is the input string length and \(M\) is the total length of the expanded output string (each character is offered and polled a constant number of times).
* **Space Complexity:** \(\mathcal{O}(M)\) to hold intermediate expanded substrings in `stack`.
* **Dual-Stack Alternative:** Instead of a single `Deque<String> stack` with delimiter markers, you can maintain two parallel stacks (`Deque<Integer> countStack` and `Deque<StringBuilder> stringStack`), calling `offerLast()` with the running `StringBuilder` upon seeing `'['` and appending to `stringStack.pollLast()` upon seeing `']'`. This avoids `sb.insert(0, ...)` array shifting on deeply nested inputs.

---

### Java `Deque` API Cheat Sheet (Stack vs. Queue)

| Role | Recommended Declaration | Why |
| :--- | :--- | :--- |
| **Stack (LIFO)** | `Deque<T> stack = new ArrayDeque<>();` | Replaces legacy `Stack<T>` (which is synchronized and slow) |
| **Queue (FIFO)** | `Deque<T> q = new ArrayDeque<>();` (or `Queue<T>`) | Faster and lighter than `LinkedList` (`Deque<T>` exposes `*First()` / `*Last()`) |

* **Best Practice (Zero Confusion):** Always use explicit `*First()` and `*Last()` methods (`offerLast`, `pollLast`, `peekLast`, `pollFirst`, etc.) instead of shorthand methods (`add`, `pop`, `push`, `offer`).
* **Why `offer*` / `poll*` / `peek*`:** They safely return `false` or `null` on full/empty deques, whereas `add*` / `remove*` / `get*` throw exceptions (`IllegalStateException` / `NoSuchElementException`).
* **Declaration Tip:** Always declare as `Deque<T> stack = new ArrayDeque<>();` (`Queue<T>` hides `*First()` / `*Last()` and `push()` / `pop()`).

```text
HEAD (First)                                      TAIL (Last)
├── offerFirst(x) / push(x) [Stack insert]        ├── offerLast(x) / offer(x) / add(x) [Queue / Tail-Stack insert]
├── pollFirst() / poll()    [Queue remove]        ├── pollLast()                       [Tail-Stack remove]
├── removeFirst() / pop()   [Stack remove]        └── peekLast()                       [Inspect tail]
└── peekFirst() / peek()    [Inspect head]
```

| Pattern | Insert | Remove | Inspect |
| :--- | :--- | :--- | :--- |
| **Stack (LIFO — at Tail) (Recommended for Nested / Monotonic)** | `offerLast(x)` | `pollLast()` | `peekLast()` |
| **Stack (LIFO — at Head)** | `offerFirst(x)` | `pollFirst()` | `peekFirst()` |
| **Queue (FIFO)** | `offerLast(x)` | `pollFirst()` | `peekFirst()` |

| Shorthand Method | Explicit Equivalent | End Affected | On Empty / Full |
| :--- | :--- | :--- | :--- |
| `offer(x)` | `offerLast(x)` | Tail | Returns `false` if full |
| `add(x)` | `addLast(x)` | Tail | Throws `IllegalStateException` if full |
| `push(x)` | `addFirst(x)` | Head | Throws `IllegalStateException` if full |
| `poll()` | `pollFirst()` | Head | Returns `null` if empty |
| `pop()` | `removeFirst()` | Head | Throws `NoSuchElementException` if empty |
| `peek()` | `peekFirst()` | Head | Returns `null` if empty |
