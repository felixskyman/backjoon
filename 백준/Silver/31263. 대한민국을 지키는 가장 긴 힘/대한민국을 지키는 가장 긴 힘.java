import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        String s = br.readLine();
        int[] dp = new int[n + 1];
        Arrays.fill(dp, 1000000);
        dp[0] = 0;
        for(int i = 0; i < n; i++) {
            if(dp[i] == 1000000) continue;
            int num = s.charAt(i) - '0';
            if(num >= 1 && num <= 9) {
                dp[i + 1] = Math.min(dp[i + 1], dp[i] + 1);
            }
            if(i + 2 <= n && s.charAt(i) != '0') {
                num = Integer.parseInt(s.substring(i, i + 2));
                if(num <= 641) {
                    dp[i + 2] = Math.min(dp[i + 2], dp[i] + 1);
                }
            }
            if(i + 3 <= n && s.charAt(i) != '0') {
                num = Integer.parseInt(s.substring(i, i + 3));
                if(num <= 641) {
                    dp[i + 3] = Math.min(dp[i + 3], dp[i] + 1);
                }
            }
        }
        System.out.println(dp[n]);
    }
}
