package CSES.Increasing_Array;

// Problem: Increasing Array
// URL : https://cses.fi/problemset/task/1094/

import java.io.*;
import java.util.*;

public class IncreasingArray {
    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() { return Integer.parseInt(next()); }
        long nextLong() { return Long.parseLong(next()); }
        double nextDouble() { return Double.parseDouble(next()); }
    }

    public static void main(String[] args) {
        FastReader sc = new FastReader();
        PrintWriter out = new PrintWriter(System.out);

        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int prev_max = arr[0];
        long moves = 0;

        for(int x : arr){
            if(x <= prev_max){
                moves += prev_max - x;
            }
            else if(x > prev_max){
                prev_max = x;
            }
        }
        out.print(moves);

        out.flush();
    }
}