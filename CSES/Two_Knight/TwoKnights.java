package CSES.Two_Knight;
// Problem: Two Knight
// Link: https://cses.fi/problemset/task/1072/

import java.io.*;
import java.util.*;

public class TwoKnights {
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
        for(long i = 1; i<=n; i++){

            long total_combination = ((i*i) * (i*i -1)) / 2;
            long total_attack = 4 * ((i - 1) * (i - 2));

            long ans = total_combination -total_attack ;

            out.print(ans + "\n");
        }
        

        out.flush();
    }
}