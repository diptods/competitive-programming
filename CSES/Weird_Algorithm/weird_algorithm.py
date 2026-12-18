# Problem: Weird Algorithm (CSES - Introductory Problems)
# Link: https://cses.fi/problemset/task/1068/

import os
import sys
 
if os.path.exists("input.txt"):
    sys.stdin = open("input.txt", "r")
    sys.stdout = open("output.txt", "w")
 
input = sys.stdin.read
 
 
def solve():
    data = input().split()
    if not data:
        return
    
    n = int(data[0])
 
    print(n, end=" ")
 
    while n != 1 :
        if n %2 == 0:
            n = n // 2
        else:
            n = (n * 3) + 1
        print(n, end=" ")
 
 
if __name__ == "__main__":
    solve()