# Two Knights

- Platform: CSES Problem Set (Introductory Problems)
- Problem Link: https://cses.fi/problemset/task/1072/


## Problem Summary
Given an integer n (1 <= n <= 10^4), for each board size k from 1 to n, output the number of ways two indistinguishable knights can be placed on a k x k chessboard so that they do not attack each other.

## Approach & Key Pitfalls
1. Complementary Counting (O(1) per k): Valid placements = Total ways to pick 2 squares - Attacking pairs:
   - Total ways: k^2 * (k^2 - 1) / 2
   - Attacking pairs: 4 * (k - 1) * (k - 2) (2 pairs per 2x3 or 3x2 block)
   - Formula works for k = 1 and k = 2 as well without special cases.
2. 64-Bit Arithmetic: Use long for n, the loop variable i, total_combination, total_attack, and ans so k^2 * (k^2 - 1) does not overflow 32-bit int.
3. Fast I/O: Read with FastReader (BufferedReader + StringTokenizer) and write with PrintWriter, calling out.flush() at the end.

## Complexity
- Time Complexity: O(n)
- Space Complexity: O(1) auxiliary space (excluding I/O buffers)

## Sample Test Cases

### Test 01
Input:
8

Output:
0
6
28
96
252
550
1056
1848