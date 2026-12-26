# 20. Trie (Prefix Tree)

* A **Trie** is a tree-like data structure used to store and retrieve strings efficiently by sharing common prefixes.
* Each node represents a single character, and paths from the `root` down to marked nodes form complete words.
* **When to use a Trie:**
    * **Prefix matching & autocomplete:** Finding all words starting with a given prefix (`startsWith`, search suggestions).
    * **Dictionary lookups:** Fast insertion and exact word search (`insert`, `search`).
    * **Word grid / backtracking problems:** Pruning invalid prefixes early during DFS (e.g., Word Search II).

---

## Core Trie Operations & Recipes

| Operation | How It Works | Time Complexity |
| :--- | :--- | :--- |
| **`insert(word)`** | Walk character by character from `root`, creating child nodes if missing, and mark `isWord = true` at the end. | $O(L)$ |
| **`search(word)`** | Traverse characters from `root`; return `true` only if the path exists **and** `curr.isWord == true`. | $O(L)$ |
| **`startsWith(prefix)`** | Traverse characters from `root`; return `true` as soon as all prefix characters exist. | $O(L)$ |
| **`topKMatches(prefix, k)`** | Navigate to the prefix end node, then run pre-order **DFS** in alphabetical order (`'a'` to `'z'`) until `k` words are collected. | $O(P + K \cdot L)$ |

*(Where $L$ = word length, $P$ = prefix length, and $K$ = number of results requested.)*

---

## Standard Trie Template (Java)

Using a fixed-size array (`new TrieNode[26]`) for lowercase English letters automatically keeps child nodes sorted in **lexicographical order**.

```java
class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isWord;
    char c;

    public TrieNode(char c) {
        this.c = c;
    }
}

class Trie {
    private final TrieNode root = new TrieNode(' ');

    public void insert(String word) {
        TrieNode curr = root;
        for (char c : word.toCharArray()) {
            if (curr.children[c - 'a'] == null) {
                curr.children[c - 'a'] = new TrieNode(c);
            }
            curr = curr.children[c - 'a'];
        }
        curr.isWord = true;
    }

    public TrieNode searchPrefix(String prefix) {
        TrieNode curr = root;
        for (char c : prefix.toCharArray()) {
            if (curr.children[c - 'a'] == null) {
                return null;
            }
            curr = curr.children[c - 'a'];
        }
        return curr;
    }
}
```

---

## Pattern: Top-K Lexicographical Prefix Search (Autocomplete)

When asked to return the **top $K$ lexicographically smallest words** matching a prefix (e.g., *Search Suggestions System*):

1. **Build the Trie:** Insert all dictionary words into the Trie ($O(N \cdot L)$).
2. **Advance Prefix Pointer:** Maintain a single pointer `curr` starting at `root` and advance it one character at a time as the query grows ($O(M)$ total instead of re-walking from `root` for every substring).
    * Once `curr` becomes `null`, no future prefixes can match—append empty lists for all remaining characters.
3. **Bounded Pre-Order DFS:** From `curr`, iterate `children` from index `0` (`'a'`) to `25` (`'z'`) and collect words using a `StringBuilder` with backtracking.
    * **Early Exit:** Stop immediately once `result.size() == k`.

### Generalized Implementation

```java
public List<List<String>> topKAutocomplete(String[] words, String searchWord, int k) {
    Trie trie = new Trie();
    for (String word : words) {
        trie.insert(word);
    }

    List<List<String>> result = new ArrayList<>();
    TrieNode curr = trie.root;
    StringBuilder prefix = new StringBuilder();

    for (char c : searchWord.toCharArray()) {
        prefix.append(c);
        if (curr != null) {
            curr = curr.children[c - 'a'];
        }

        List<String> matches = new ArrayList<>();
        if (curr != null) {
            dfs(curr, prefix, matches, k);
        }
        result.add(matches);
    }
    return result;
}

private void dfs(TrieNode node, StringBuilder path, List<String> matches, int k) {
    if (matches.size() == k) {
        return;
    }
    if (node.isWord) {
        matches.add(path.toString());
    }
    for (TrieNode child : node.children) {
        if (child != null) {
            path.append(child.c);
            dfs(child, path, matches, k);
            path.deleteCharAt(path.length() - 1); // backtrack
        }
    }
}
```

---

## Trade-offs & Optimization Tips

* **Fixed Array (`TrieNode[26]`) vs. `HashMap<Character, TrieNode>`:**
    * Use `TrieNode[26]` when the character set is small (lowercase English) and **alphabetical ordering** is needed without sorting.
    * Use `HashMap` when the character set is large/sparse (Unicode, symbols) to save memory.
* **Precomputing Suggestions on Nodes:**
    * If `products` is sorted first, each `TrieNode` can store a `List<String> suggestions` (capped at size $K$) during `insert()`, making prefix queries $O(1)$ per character without needing DFS.
* **Alternative Approach (Sorting + Binary Search):**
    * Sort the array ($O(N \log N)$) and binary search for each prefix ($O(M \log N)$)—uses $O(1)$ extra space compared to a Trie's $O(N \cdot L)$ node memory.
