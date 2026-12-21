# Missing Number

* **Platform:** CSES Problem Set (Introductory Problems)
* **Problem Link:** [CSES 1083 - Missing Number](https://cses.fi/problemset/task/1083)
* **Time Limit:** 1.00 s
* **Memory Limit:** 512 MB

## 📝 Problem Summary
Given an integer `n` (`2 ≤ n ≤ 2 × 10⁵`) and `n - 1` distinct integers between `1` and `n` in arbitrary order, find and print the single missing number.

## 💡 Approach & Key Pitfalls
1. **Sum Formula (Gauss's Trick):** Calculate the expected sum of all integers from `1` to `n` using:
   > `expected_sum = n * (n + 1) / 2`

   Read the `n - 1` input numbers, accumulate their `found_sum`, and print `expected_sum - found_sum`. No sorting or extra array is required.
2. **Avoid 32-bit Integer Overflow:** When `n = 2 × 10⁵`, `n * (n + 1) ≈ 4 × 10¹⁰`, which exceeds the 32-bit `int` limit (`≈ 2.14 × 10⁹`). Use 64-bit integers (`long` in Java / `long long` in C++) for `expected_sum`, `found_sum`, and the multiplication itself.
3. **Fast I/O:** Use `BufferedReader` + `StringTokenizer` (Java) or `ios::sync_with_stdio(false)` (C++) so reading `2 × 10⁵` integers stays well under the 1.00 s limit.

## ⏱️ Complexity
* **Time Complexity:** `O(n)` — single pass over the `n - 1` inputs.
* **Space Complexity:** `O(1)` auxiliary space (if summed on the fly without storing an array).

## 🧪 Sample Test Cases

### Test 01
**Input:**
```text
5
2 3 1 5
```

**Output:**
```text
4
```

### Test 02
**Input:**
```text
2
2
```

**Output:**
```text
1
```
