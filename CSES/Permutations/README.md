# Permutations

- **Platform:** CSES Problem Set (Introductory Problems)
- **Problem Link:** [CSES 1070 - Permutations](https://cses.fi/problemset/task/1070/)
- **Time Limit:** 1.00 s
- **Memory Limit:** 512 MB

## 📝 Problem Summary
Given an integer `n` (`1 ≤ n ≤ 10⁶`), construct a "beautiful" permutation of the integers `1, 2, ..., n` such that **no two adjacent elements have a difference of `1`**. If no such permutation exists, print `NO SOLUTION`.

## 💡 Approach & Key Pitfalls
1. **Parity Interleaving (Constructive):** Separate even and odd numbers to avoid adjacent differences of `1`:
   - Print all **even** numbers from `2` up to `n` (e.g., `2, 4, 6, ...`), then all **odd** numbers from `1` up to `n` (e.g., `1, 3, 5, ...`).
   - Because even-to-even and odd-to-odd gaps are at least `2`, the only possible `|a - b| == 1` boundary is where the even block meets the odd block—which works for `n = 1` and for all `n ≥ 4`.
2. **Impossible Edge Cases (`n = 2` and `n = 3`):**
   - For `n = 2`, the only permutations are `[1, 2]` and `[2, 1]`, both with adjacent difference `1`.
   - For `n = 3`, `2` differs by `1` from both `1` and `3`, so placing it anywhere forces an invalid adjacent pair.
3. **Fast Output Formatting:** With `n` up to `10⁶`, printing with repeated `System.out.println` calls can be slow or risk TLE—buffer output with `StringBuilder` or `PrintWriter`.

## ⏱️ Complexity
- **Time Complexity:** `O(n)` — single linear pass to emit evens and odds.
- **Space Complexity:** `O(1)` auxiliary space (or `O(n)` if storing the full output buffer before printing).

## 🧪 Sample Test Cases

### Test 01
**Input:**
```text
5
```

**Output:**
```text
4 2 5 3 1
```

### Test 02
**Input:**
```text
3
```

**Output:**
```text
NO SOLUTION
```