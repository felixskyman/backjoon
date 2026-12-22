import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        long[] dp = new long[n];
        long[] a = new long[n];
        long[] arr = new long[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        long sum = 0;
        for(int i=0; i<n; i++) {
            a[i] = Long.parseLong(st.nextToken());
        }
        StringTokenizer def = new StringTokenizer(br.readLine());
        int[] b = new int[n];
        for(int i=0; i<n; i++) {
            b[i] = Integer.parseInt(def.nextToken());
            if(b[i] == 0) {
                arr[i] = a[i];
            } else {
                arr[i] = -a[i];
                sum += a[i];
            }
        }
        dp[0] = arr[0];
        for(int i=1; i<n; i++) {
            dp[i] = Math.max(dp[i-1] + arr[i], arr[i]);
        }
        long max = dp[0];
        for(int i=1; i<n; i++) {
            max = Math.max(max, dp[i]);
        }
        System.out.println(sum + max);
    }
}
