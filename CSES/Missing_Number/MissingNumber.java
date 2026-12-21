package CSES.Missing_Number; //remove package in cses for runtime

// Problem: Missing Number
import java.io.*;
import java.util.*;

public class MissingNumber {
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
        int[] arr = new int[n-1];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        long expected_sum = 1L * n * (n + 1) / 2;
        long found_sum = 0;

        for(int i : arr){
            found_sum += i;
        }

        out.print(expected_sum-found_sum);


        out.flush();
    }
}