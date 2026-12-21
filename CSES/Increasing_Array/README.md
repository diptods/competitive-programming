# Increasing Array

* **Platform:** CSES Problem Set (Introductory Problems)
* **Problem Link:** [CSES 1094 - Increasing Array](https://cses.fi/problemset/task/1094/)
* **Time Limit:** 1.00 s
* **Memory Limit:** 512 MB

## 📝 Problem Summary
Given an array of `n` (`1 ≤ n ≤ 2 × 10⁵`) integers (`1 ≤ xᵢ ≤ 10⁹`), modify the array so that it is non-decreasing (every element is at least as large as the previous element). On each move, you can increase any single element by `1`. Find and print the minimum total number of moves required.

## 💡 Approach & Key Pitfalls
1. **Greedy Single-Pass Scan:** Traverse the array from left to right while tracking the running maximum value seen so far (`prev_max = arr[0]`):
   * If `arr[i] < prev_max`, add `prev_max - arr[i]` to `moves` (raising `arr[i]` just enough to match `prev_max`, since raising it higher would never save moves later).
   * Otherwise, update `prev_max = arr[i]`.
2. **Avoid 32-bit Integer Overflow:** In the worst case (e.g., `10⁹` followed by `1, 1, ..., 1` repeated `2 × 10⁵` times), the total number of moves reaches `≈ 2 × 10¹⁴`, which far exceeds the 32-bit `int` limit (`≈ 2.14 × 10⁹`). Always store `moves` in a 64-bit integer (`long` in Java / `long long` in C++).
3. **O(1) Space Optimization:** You don't even need to store the full array in memory—just read the first element into `prev_max` and compare each incoming number against it on the fly.

## ⏱️ Complexity
* **Time Complexity:** `O(n)` — single linear pass over the `n` elements.
* **Space Complexity:** `O(1)` auxiliary space when processed on the fly (`O(n)` if stored in an array).

## 🧪 Sample Test Cases

### Test 01
**Input:**
```text
5
3 2 5 1 7
```

**Output:**
```text
5
```

### Test 02
**Input:**
```text
3
1 2 3
```

**Output:**
```text
0
```
