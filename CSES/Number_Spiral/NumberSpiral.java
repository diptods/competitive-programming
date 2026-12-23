// Problem: Number Spiral
// Link: https://cses.fi/problemset/task/1071/


import java.io.*;
import java.util.*;

public class NumberSpiral {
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

        int t = sc.nextInt();

        while (t-- > 0) {
            long ans = 0;
            long y = sc.nextLong();             // row val
            long x = sc.nextLong();             // col val

            long d = Math.max(y, x);
            if (x != y) {
                if (d % 2 == 0) {               // even
                    if (y == d) {
                        ans = d * d - x + 1;
                    } else {
                        ans = (d - 1) * (d - 1) + y;
                    }

                } else if (d % 2 == 1) {         // odd
                    if (y == d) {
                        ans = (d - 1) * (d - 1) + x;
                    } else {
                        ans = d * d - y + 1;
                    }
                }
            }
            else if(x == y){
                ans = d*d - d + 1;
            }

            out.print(ans + "\n");

        }

        out.flush();
    }
}