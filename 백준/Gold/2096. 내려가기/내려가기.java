import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int[][] arr = new int[n][3];
        int[][] dp = new int[n][3];
        int[][] mdp=new int[n][3];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            for (int j = 0; j < 3; j++) {
                arr[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        for(int i=0;i<3;i++) {
        	dp[0][i]=arr[0][i];
        	mdp[0][i]=arr[0][i];
        }
        for (int i = 1; i < n; i++) {
            dp[i][0] = Math.max(dp[i-1][0], dp[i-1][1]) + arr[i][0];
            dp[i][1] = Math.max(dp[i-1][0],Math.max(dp[i-1][1], dp[i-1][2])) + arr[i][1];
            dp[i][2] = Math.max(dp[i-1][1], dp[i-1][2]) + arr[i][2];
            mdp[i][0] = Math.min(mdp[i-1][0], mdp[i-1][1]) + arr[i][0];
            mdp[i][1] = Math.min(mdp[i-1][0],Math.min(mdp[i-1][1], mdp[i-1][2])) + arr[i][1];
            mdp[i][2] = Math.min(mdp[i-1][1], mdp[i-1][2]) + arr[i][2];
        }
        int answer=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<3;i++) {
        	answer=Math.max(answer, dp[n-1][i]);
        	min = Math.min(min, mdp[n-1][i]);
        }
        System.out.println(answer+" "+min);
	}
}