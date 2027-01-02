import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        int n=Integer.parseInt(st.nextToken());
        int m=Integer.parseInt(st.nextToken());
        int[][] arr=new int[n][2];
        int[] dp=new int[m+1];
        for(int i=0;i<n;i++) {
        	st=new StringTokenizer(br.readLine());
        	arr[i][0]=Integer.parseInt(st.nextToken());
        	arr[i][1]=Integer.parseInt(st.nextToken());
        }
        for(int i=0;i<n;i++) {
            int weight = arr[i][0];
            int value = arr[i][1];
        	for(int j=m;j>=weight;j--) {
        		dp[j]=Math.max(dp[j],dp[j-weight]+value);
        	}
        }
        System.out.println(dp[m]);
	}
}