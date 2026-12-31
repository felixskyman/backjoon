import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb=new StringBuilder();
        int t=Integer.parseInt(br.readLine());
        for(int i=0;i<t;i++) {
        	int n = Integer.parseInt(br.readLine());
        	int[][] arr=new int[2][n];
        	int[][] dp=new int[2][n];
        	for(int j=0;j<2;j++) {
        		StringTokenizer st=new StringTokenizer(br.readLine());
        		for(int z=0;z<n;z++) {
        			arr[j][z]=Integer.parseInt(st.nextToken());
        		}
        	}
        	dp[0][0]=arr[0][0];
        	dp[1][0]=arr[1][0];
        	if (n > 1) {
        	    dp[0][1] = arr[1][0] + arr[0][1];
        	    dp[1][1] = arr[0][0] + arr[1][1];
        	}
        	for(int j=2;j<n;j++) {
        		dp[0][j]=Math.max(dp[1][j-1], Math.max(dp[0][j-2],dp[1][j-2]))+arr[0][j];
        		dp[1][j]=Math.max(dp[0][j-1], Math.max(dp[0][j-2], dp[1][j-2]))+arr[1][j];
        	}
        	sb.append(Math.max(dp[0][n-1], dp[1][n-1])+"\n");
        }
        System.out.println(sb);
    }
}
