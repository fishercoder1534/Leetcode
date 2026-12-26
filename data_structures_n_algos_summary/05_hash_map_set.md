## 05. Hash Map, Set

### Overview
* **Hash Map / Set** is a fundamental technique for $\mathcal{O}(1)$ average-time lookup, existence checks, and frequency counting, typically reducing $\mathcal{O}(n^2)$ nested comparisons down to $\mathcal{O}(n)$ linear scans.
* **Core Components:**
    * **Membership / Existence Check (`Set`):** Tracks unique elements seen so far or compares whether two collections share the exact same set of distinct keys.
    * **Frequency Counting (`Map`):** Maps each distinct key to its occurrence count (`getOrDefault(key, 0) + 1`), enabling multiset equivalence checks regardless of element order.
    * **Primitive Array Optimization (`int[26]`):** When keys are bounded to lowercase English letters (`'a'`–`'z'`), replace `HashMap<Character, Integer>` and `HashSet<Character>` with a fixed `int[26]` array to eliminate autoboxing, hash collisions, and heap allocations.

---

### General Pattern: `HashMap` & `HashSet` (Arbitrary Types)

```java
boolean checkFrequencyAndSetEquivalence(String s1, String s2) {
    if (s1.length() != s2.length()) return false;

    // 1. COUNT: Map each unique element to its frequency
    Map<Character, Integer> freq1 = new HashMap<>();
    Map<Character, Integer> freq2 = new HashMap<>();
    for (int i = 0; i < s1.length(); i++) {
        freq1.put(s1.charAt(i), freq1.getOrDefault(s1.charAt(i), 0) + 1);
        freq2.put(s2.charAt(i), freq2.getOrDefault(s2.charAt(i), 0) + 1);
    }

    // 2. KEY SET PARITY: Verify both maps contain the exact same unique keys
    if (!freq1.keySet().equals(freq2.keySet())) {
        return false;
    }

    // 3. MULTISET EQUIVALENCE: Compare sorted frequency distributions (order-independent)
    List<Integer> counts1 = new ArrayList<>(freq1.values());
    List<Integer> counts2 = new ArrayList<>(freq2.values());
    Collections.sort(counts1);
    Collections.sort(counts2);

    return counts1.equals(counts2);
}
```

---

### Optimized Pattern: Fixed Array `int[26]` (Constrained Alphabet)

* **Overview:** Instead of allocating `HashMap` and `HashSet` objects, this pattern uses two primitive `int[26]` arrays to track both **key presence** (`freq[i] > 0`) and **frequency counts** simultaneously in $\mathcal{O}(1)$ auxiliary space.
* **Core Components:**
    * **Index Mapping:** Convert character `c` to an array index via `c - 'a'`.
    * **XOR Key-Set Check (`(freq1[i] == 0) != (freq2[i] == 0)`):** Acts as a boolean XOR—returns `true` (mismatch) if a character exists in one string (`> 0`) while missing from the other (`== 0`).
    * **In-Place Multiset Sort (`Arrays.sort`):** Detaches counts from specific letters in $\mathcal{O}(26 \log 26) = \mathcal{O}(1)$ time to verify whether frequency distributions match (e.g., LeetCode 1657).

```java
boolean closeStrings(String word1, String word2) {
    if (word1.length() != word2.length()) return false;

    // 1. INITIALIZE & COUNT: Fixed-size arrays replace HashMap<Character, Integer>
    int[] freq1 = new int[26];
    int[] freq2 = new int[26];
    for (int i = 0; i < word1.length(); i++) {
        freq1[word1.charAt(i) - 'a']++;
        freq2[word2.charAt(i) - 'a']++;
    }

    // 2. SET PARITY (XOR): Ensure both strings share the exact same unique character set
    for (int i = 0; i < 26; i++) {
        if ((freq1[i] == 0) != (freq2[i] == 0)) {
            return false;
        }
    }

    // 3. MULTISET CHECK: Sort frequency arrays to compare count distributions
    Arrays.sort(freq1);
    Arrays.sort(freq2);

    return Arrays.equals(freq1, freq2);
}
```
