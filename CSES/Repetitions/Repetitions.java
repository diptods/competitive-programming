package CSES.Repetitions;

// Problem: Repetitions
import java.io.*;
import java.util.*;

public class Repetitions {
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

        String str = sc.next();
        int count = 1;
        int max = 1;

        for (int i = 1; i < str.length(); i++){
            if (str.charAt(i) == str.charAt(i-1)) {
                count++;
            }
            else{
                count = 1;
            }
            max = Math.max(max, count);
        }

        

        out.print(max);
        

        out.flush();
    }
}