# 19. Bit Manipulation

* **`^` exclusive or:**
    * This is incredibly useful in CS:
        * **The XOR operator (`^`) outputs `true` if only one condition is true, canceling out identical values:**

          | Value A | Value B | Result (A ^ B) |
                      | :--- | :--- | :--- |
          | `false` | `false` | `false` |
          | `false` | `true` | `true` |
          | `true` | `false` | `true` |
          | `true` | `true` | `false` |
        * **A number `^` with itself will result in zero:**
            * `num1 ^ num1 = 0`
        * **Toggling state:** Any number `^` with **_one_** will toggle every bit of this number:
            * It flips between 0 and 1 each time it runs:
            * `8 ^ 1 = 9` $\rightarrow$ `1000 ^ 0001 = 1001` $\rightarrow$ `9`
            * `7 ^ 1 = 6` $\rightarrow$ `0111 ^ 0001 = 0110` $\rightarrow$ `6`
            * `3 ^ 1 = 2` $\rightarrow$ `0011 ^ 0001 = 0010` $\rightarrow$ `2`
        * **It's perfectly reversible:**
            * **Encrypting:** Message `^` Key = Secret
                * 12 (message) `^` 7 (key) = 11 (secret)
                * `1100 ^ 0111 = 1011`
            * **Decrypting:** Secret `^` Key = Message
                * 11 (secret) `^` 7 (key) = 12 (message)
                * `1011 ^ 0111 = 1100`

---

## Common Bit Manipulation Recipes

| Task | Bitwise Expression | How It Works | Examples |
| :--- | :--- | :--- | :--- |
| **Check if i-th bit is set** | `(num & (1 << i)) != 0` | Shifts `1` left by `i` and masks `num` with `&`. | `(5 & (1 << 2)) != 0` &rarr; `True` (since `5` is `0101` and `1<<2` is `0100`) |
| **Set i-th bit** | `num \| (1 << i)` | Uses `\|` to set the i-th bit to `1`. | `5 \| (1 << 1)` &rarr; `7` (`0101 \| 0010 = 0111`) |
| **Clear i-th bit** | `num & ~(1 << i)` | Uses `&` with the inverse of the shifted mask. | `5 & ~(1 << 2)` &rarr; `1` (`0101 & ~0100 = 0001`) |
| **Toggle i-th bit** | `num ^ (1 << i)` | Flips the i-th bit using `^`. | `5 ^ (1 << 1)` &rarr; `7` (`0101 ^ 0010 = 0111`) |
| **Bitwise NOT / Complement** | `~num` | Flips every single bit in its binary representation (`0`s become `1`s, `1`s become `0`s). | `~5` &rarr; `-6` (using 32-bit signed integers, flips `0101` to `...1010`) |
| **Check if number is a power of 2** | `n > 0 && (n & (n - 1)) == 0` | Powers of 2 have only a single `1` bit; subtracting 1 flips all trailing bits. | `4 & 3` &rarr; `0` (`True`) |
| **Clear the rightmost set bit** | `n & (n - 1)` | Quickly strips off the lowest active `1` bit. | `6 & 5` &rarr; `4` (`0110 & 0101 = 0100`) |
| **Isolate the rightmost set bit** | `x & (-x)` | Returns a number with only the lowest `1` bit left. | `6 & -6` &rarr; `2` (`0110 & 1010 = 0010`) |

---

## Isolating the Lowest Set Bit (`x & -x`)

The bitwise trick `x & -x` extracts the **rightmost `1` bit** of `x` and turns all other bits to `0`.

* **Alignment & Block Size:** If `x` ends with $k$ trailing zeros in binary, `x & -x` evaluates to $2^k$, giving the exact maximum power-of-2 block size aligned with `x`.
* **How Two's Complement Works:** Computers represent `-x` by flipping all bits of `x` (`~x`) and adding `1`. Adding `1` triggers a carry that flips all trailing zeros back to `0` until it hits the rightmost `1`, leaving only that single bit matching `x` while every bit to its left is inverted.

### Step-by-Step Example (`x = 12`)

1. **Binary representation of `12`:**
   `0000 1100` (8 + 4 = 12; ends in two `0`s, so aligned to $2^2 = 4$)
2. **Flip all bits (`~12`):**
   `1111 0011`
3. **Add `1` to get `-12` (Two's Complement):**
   `1111 0011 + 1 = 1111 0100`
4. **Perform Bitwise AND (`12 & -12`):**
   ```text
     0000 1100   (12)
   & 1111 0100  (-12)
   -----------
     0000 0100   (Decimal: 4)
   ```

* **Result Takeaway:** Every bit to the left of the rightmost `1` is opposite between `x` and `-x` (`1 & 0 = 0`), and every bit to the right is `0` in both (`0 & 0 = 0`), so only the lowest `1` bit survives. Because `12` ends in two zeros, it can start a CIDR block of at most **4** IPs (`12, 13, 14, 15`), but not a block of 8 (which must start at `8` or `16`).

---

## 32-Bit Bitwise NOT (~) Deep Dive

Below are the comprehensive 32-bit binary representations and mathematical formulas for the bitwise NOT operation on both positive and negative integers.

| Operation | Mathematical Formula | 32-Bit Input Binary Representation | 32-Bit Flipped Binary Output | Decimal Result | Explanation |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **`~5`** | `~x = -(x + 1)`<br>`~5 = -(5 + 1) = -6` | `00000000 00000000 00000000 00000101` | `11111111 11111111 11111111 11111010` | **`-6`** | Flipping all bits of positive `5` sets the sign bit (the first bit) to `1`, signaling a negative integer. In standard Two's Complement encoding, this specific sequence evaluates to `-6`. |
| **`~-5`** | `~x = -(x + 1)`<br>`~(-5) = -(-5 + 1) = 4` | `11111111 11111111 11111111 11111011` | `00000000 00000000 00000000 00000100` | **`4`** | Flipped from negative `-5` (which begins with all `1`s), the output clearing all higher-order bits to `0` leaves only the 3rd bit set, which evaluates to a positive `4`. |

A good way to help memorize this is: step 1: add one to it; step 2: change the sign. Then you'll get the Bitwise NOT result of a given number.

---

## Advanced Recipes & Use Cases

### 1. Parity Checking & State Tracking via Bitmasks

When tracking a property with binary properties (like **Even vs Odd** or **True vs False**) across an alphabet or constrained set of choices, map individual items to explicit binary bits (`1 << i`) inside a single integer instead of using arrays or hash tables.

Combining this pattern with a **Prefix Snapshot Array** allows you to perform subrange parity checks in constant time.

#### How it Applies to the Prefix Array
Every snapshot in your `prefixMasks` array contains the running history of all characters from the **very beginning of the string** up to that point.

When you ask for a specific window from `left` to `right`, you can break the history down into two parts:

1. **The Prefix Trash:** The letters from index 0 up to `left - 1` (letters you don't care about).
2. **The Target Window:** The letters from index `left` to `right` (letters you do care about).

When you look up the two snapshots and XOR ($\oplus$) them together, look at what happens:

$$\text{Snapshot at End} = (\text{Prefix Trash}) \oplus (\text{Target Window})$$
$$\text{Snapshot before Start} = (\text{Prefix Trash})$$

$$\text{Combined} = [(\text{Prefix Trash}) \oplus (\text{Target Window})] \oplus (\text{Prefix Trash})$$

Because order doesn't matter in XOR, the two **Prefix Trash** histories smash into each other and completely cancel out:

$$\text{Combined} = [(\text{Prefix Trash}) \oplus (\text{Prefix Trash})] \oplus (\text{Target Window})$$
$$\text{Combined} = 0 \oplus (\text{Target Window})$$
$$\text{Combined} = \text{Target Window}$$

#### The Bottom Line
The computer doesn't need to count the window from scratch because **XOR perfectly vaporizes the history of the letters that came before your window started**, leaving you with the exact odd/even counts of only the characters inside your range.

#### Implementation Blueprint (Java)

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Boolean> canMakePaliQueries(String s, int[][] queries) {
        int n = s.length();
        // Stores odd/even frequency switches from s[0...i-1]
        int[] prefixMasks = new int[n + 1];
        
        int currentMask = 0;
        for (int i = 0; i < n; i++) {
            // Shift 1 by character index (0-25) and XOR to flip between odd (1) and even (0)
            currentMask ^= (1 << (s.charAt(i) - 'a'));
            prefixMasks[i + 1] = currentMask;
        }
        
        List<Boolean> ans = new ArrayList<>(queries.length);
        for (int[] query : queries) {
            int left = query[0];
            int right = query[1];
            int k = query[2];
            
            // Duplicate history before 'left' cancels to 0, isolating the window flags in O(1)
            int substringMask = prefixMasks[right + 1] ^ prefixMasks[left];
            
            // Count total bits set to 1 (characters with odd counts)
            int oddCount = Integer.bitCount(substringMask);
            
            // Every single replacement fixes 2 odd counts simultaneously
            ans.add(oddCount / 2 <= k);
        }
        return ans;
    }
}
```

* 1177. Can Make Palindrome from Substring

---

### 2. Counting Set Bits (Hamming Weight & DP Over `0..n`)

When you need to count the number of `1`-bits (set bits) in an integer without built-in hardware intrinsics like `Integer.bitCount(n)`, you can either jump directly between set bits or inspect the least significant bit one shift at a time.

#### Single-Integer Approaches

##### A. Brian Kernighan's Algorithm ($\mathcal{O}(k)$)
Subtracting `1` from `n` flips the **rightmost `1`-bit** to `0` and turns all trailing `0`s after it into `1`s. Performing a bitwise `AND` with the original `n` zeroes out that lowest set bit while leaving all higher bits intact:

$$\begin{aligned}
n &= 12 \quad (\texttt{1100}_2) \\
n - 1 &= 11 \quad (\texttt{1011}_2) \\
n \ \& \ (n - 1) &= 8 \quad \ (\texttt{1000}_2) \quad \leftarrow \text{Rightmost } 1 \text{ cleared}
\end{aligned}$$

* **Time Complexity:** $\mathcal{O}(k)$, where $k$ is the number of set bits (at most $32$ for a standard `int`).
* **Negative Numbers:** Works natively with two's complement negative integers as long as the loop condition checks `n != 0` rather than `n > 0`.

```java
public int countSetBits(int n) {
    int count = 0;
    while (n != 0) {
        n &= (n - 1); // Clears the rightmost 1-bit
        count++;
    }
    return count;
}
```

##### B. Unsigned Right-Shift Approach ($\mathcal{O}(32)$)
Check the least significant bit using `n & 1` and shift right until `n` becomes `0`.

```java
public int countSetBitsShift(int n) {
    int count = 0;
    while (n != 0) {
        count += (n & 1); // Add 1 if the last bit is set
        n >>>= 1;         // Unsigned right shift (fills leftmost bit with 0)
    }
    return count;
}
```

* **Important:** Always use the unsigned right shift (`>>>=`) instead of signed right shift (`>>=`). Using `>>=` on a negative number shifts in `1`s from the left, causing an infinite loop.

---

#### Scaling to a Range (`0` to `n`) in $\mathcal{O}(n)$ Time
Instead of counting bits from scratch for every number from $0$ to $n$ ($\mathcal{O}(n \log n)$), combine bit manipulation with **Dynamic Programming** to reuse the already computed result of a strictly smaller number.

##### Approach 1: Right Shift + Last Bit (`i >> 1`) — *Most Intuitive*
Shifting a number right by `1` (`i >> 1`) drops its least significant bit (equivalent to integer division `i / 2`). Since `i >> 1` is strictly smaller than `i`, its bit count is already stored in `dp[i >> 1]`. Add `1` if the dropped last bit (`i & 1`) was set.

* **Recurrence:** `dp[i] = dp[i >> 1] + (i & 1)`

```java
class Solution {
    public int[] countBits(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i >> 1] + (i & 1);
        }
        return dp;
    }
}
```

**Walkthrough (`n = 5`):**

* `dp[0] = 0` (`0`)
* `dp[1] = dp[0] + (1 & 1) = 0 + 1 = 1` (`1`)
* `dp[2] = dp[1] + (2 & 1) = 1 + 0 = 1` (`10`)
* `dp[3] = dp[1] + (3 & 1) = 1 + 1 = 2` (`11`)
* `dp[4] = dp[2] + (4 & 1) = 1 + 0 = 1` (`100`)
* `dp[5] = dp[2] + (5 & 1) = 1 + 1 = 2` (`101`)

##### Approach 2: Brian Kernighan's DP (`i & (i - 1)`) — *Alternative $\mathcal{O}(n)$*
Clearing the rightmost set bit leaves a strictly smaller number `i & (i - 1)` that has **exactly one fewer** `1`-bit than `i`.

* **Recurrence:** `dp[i] = dp[i & (i - 1)] + 1`

```java
class Solution {
    public int[] countBits(int n) {
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = dp[i & (i - 1)] + 1;
        }
        return dp;
    }
}
```

##### Complexity Analysis
* **Time Complexity:** $\mathcal{O}(n)$ — Single pass from $1$ to $n$ with $\mathcal{O}(1)$ bitwise operations per element.
* **Space Complexity:** $\mathcal{O}(1)$ auxiliary space ($\mathcal{O}(n)$ including the required `dp` output array).

##### Related Problems
338. Counting Bits
191. Number of 1 Bits
