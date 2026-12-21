# Repetitions

* **Platform:** CSES Problem Set (Introductory Problems)
* **Problem Link:** [CSES 1069 - Repetitions](https://cses.fi/problemset/task/1069/)
* **Time Limit:** 1.00 s
* **Memory Limit:** 512 MB

## 📝 Problem Summary
Given a DNA sequence string of length `n` (`1 ≤ n ≤ 10⁶`) consisting of characters `A`, `C`, `G`, and `T`, find and print the length of the longest contiguous substring containing only one type of character.

## 💡 Approach & Key Pitfalls
1. **Single-Pass Streak Tracking:** Initialize `current_streak = 1` and `max_streak = 1`. Loop through the string from index `1` to `n - 1`:
   * If `s[i] == s[i - 1]`, increment `current_streak` by `1`.
   * Otherwise, reset `current_streak` back to `1`.
   * Update `max_streak = max(max_streak, current_streak)` at every step.
2. **Don't Forget Trailing Streaks:** Updating `max_streak` inside the loop (rather than only inside the `else` branch) ensures you don't miss a winning repetition that extends all the way to the last character of the string.
3. **Fast String Input:** With `n` up to `10⁶`, read the entire string at once using `BufferedReader` (`br.readLine()`) in Java or `cin >> s` with fast I/O in C++. Standard `int` is sufficient for all counters.

## ⏱️ Complexity
* **Time Complexity:** `O(n)` — single linear scan over the string.
* **Space Complexity:** `O(n)` to store the input string (`O(1)` auxiliary space).

## 🧪 Sample Test Cases

### Test 01
**Input:**
```text
ATTCGGGA
```

**Output:**
```text
3
```

### Test 02
**Input:**
```text
AAAAA
```

**Output:**
```text
5
```
