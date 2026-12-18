package CSES.Weird_Algorithm;
// Problem: Weired Algorithm
// Link: https://https://cses.fi/problemset/task/1068/

import java.io.*;
import java.util.*;

public class WeirdAlgorithm {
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

        long n = sc.nextLong();
        out.print(n + " ");

        while(n != 1){
            if(n % 2 == 0){
                n = n / 2;
            }
            else{
                n = (n * 3) + 1;
            }

            out.print(n + " ");
        }

        out.flush();
    }
}