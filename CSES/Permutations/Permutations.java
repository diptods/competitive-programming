package CSES.Permutations;
// Problem: Permutations
//URL : https://cses.fi/problemset/task/1070


import java.io.*;
import java.util.*;

public class Permutations {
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
        StringBuilder sb = new StringBuilder();

        if( (n == 2) || (n == 3) ){
            out.print("NO SOLUTION");
        }
        else if(n == 1){
            out.print("1");
        }
        else if( n >= 4){
            for(int i = 2; i<= n ; i+=2){
                sb.append(i).append(' ');
            }
            for(int i = 1; i <= n; i += 2){
                sb.append(i).append(' ');
            }
        }
        out.print(sb.toString());

        out.flush();
    }
}