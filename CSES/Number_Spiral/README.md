# Number Spiral

- **Platform:** CSES Problem Set (Introductory Problems)
- **Problem Link:** [CSES 1071 - Number Spiral](https://cses.fi/problemset/task/1071/)
- **Time Limit:** 1.00 s
- **Memory Limit:** 512 MB

## 📝 Problem Summary
Given `t` queries of coordinates `(y, x)` (where `y` is the 1-based row and `x` is the 1-based column, `1 ≤ y, x ≤ 10⁹`) in an infinite spiral grid starting with `1` at `(1, 1)`, output the number located at `(y, x)` for each query.

## 💡 Approach & Key Pitfalls
1. **Layer & Parity Math (O(1)):** Group the grid into square layers `d = Math.max(y, x)`, where layer `d` spans `(d - 1)² + 1` to `d²`:
   - **Diagonal (`x == y`):** `d * d - d + 1`
   - **Even layer (`d % 2 == 0`):** if `y == d` use `d * d - x + 1`, else `(d - 1) * (d - 1) + y`
   - **Odd layer (`d % 2 == 1`):** if `y == d` use `(d - 1) * (d - 1) + x`, else `d * d - y + 1`
2. **64-Bit Overflow & No Simulation Loops:** `d²` can reach `10¹⁸`, so use `long` for `y`, `x`, `d`, and `ans`—never cast to `int` or loop `start..end` (which causes overflow/TLE).
3. **Reset Per Query & Fast I/O:** Reset `ans` inside `while (t-- > 0)` and use `FastReader` + `PrintWriter` (`out.flush()` at the end) to avoid I/O bottlenecks.

## ⏱️ Complexity
- **Time Complexity:** `O(t)` — constant-time arithmetic per query.
- **Space Complexity:** `O(1)` auxiliary space (excluding I/O buffers).

## 🧪 Sample Test Cases

### Test 01
**Input:**
```text
3
2 3
1 1
4 2
```

**Output:**

```text
8
1
15
```