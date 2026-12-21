# Weird Algorithm

* **Platform:** CSES Problem Set (Introductory Problems)
* **Problem Link:** [CSES 1068 - Weird Algorithm](https://cses.fi/problemset/task/1068)
* **Time Limit:** 1.00 s
* **Memory Limit:** 512 MB

## 📝 Problem Summary
Given a positive integer `n` (`1 ≤ n ≤ 10⁶`):
* If `n` is **even**, divide it by `2`.
* If `n` is **odd**, multiply it by `3` and add `1`.
* Repeat until `n` becomes `1`, printing every value in the sequence separated by spaces.

## 💡 Approach & Key Pitfall
1. **Direct Simulation:** Print the current value of `n` in a `while (n != 1)` loop, updating `n` at each step until it reaches `1`, then print `1` at the end.
2. **Avoid 32-bit Integer Overflow:** Even though the initial input is at most `10⁶`, intermediate values in the Collatz sequence can temporarily exceed the 32-bit signed `int` limit (`≈ 2.14 × 10⁹`)—for example, starting at `n = 138367` spikes past `2.7 × 10⁹`. Use 64-bit integers (`long` in Java / `long long` in C++) to avoid silent overflow.

## ⏱️ Complexity
* **Time Complexity:** `O(k)`, where `k` is the number of steps until `n` reaches `1` (for `n ≤ 10⁶`, `k ≤ 525`).
* **Space Complexity:** `O(1)` auxiliary space.

## 🧪 Sample Test Cases

### Test 01
**Input:**
```text
3
```

**Output:**
```text
3 10 5 16 8 4 2 1
```

### Test 02
**Input:**
```text
7
```

**Output:**
```text
7 22 11 34 17 52 26 13 40 20 10 5 16 8 4 2 1
```
