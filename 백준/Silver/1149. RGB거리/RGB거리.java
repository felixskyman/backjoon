/*
 * [1149] RGB거리 (실버1)
 *
 * 1. 문제 요약 : RGB거리에는 집이 N개 있다. 거리는 선분으로 나타낼 수 있고, 1번 집부터 N번 집이 순서대로 있다.
 *               - 1번 집의 색은 2번 집의 색과 같지 않아야 한다.
 *               - N번 집의 색은 N-1번 집의 색과 같지 않아야 한다.
 *               - i(2 ≤ i ≤ N-1)번 집의 색은 i-1번, i+1번 집의 색과 같지 않아야 한다.
 *               규칙을 만족하면서 모든 집을 칠하는 비용의 최솟값을 구해보자.
 *
 * 2. 핵심 아이디어 : DP를 이용해 각 집을 특정 색으로 칠했을 때의 누적 최소 비용을 갱신한다.
 *                   현재 집의 색과 이전 집의 색이 겹치지 않도록 이전 집의 나머지 두 색 중 최솟값을 선택한다.
 *
 * 3. 주요 메서드 / 자료구조 : 2차원 배열(costs, dp), Math.min()
 *
 * 4. 시간 복잡도 : O(N)
 *
 * 5. 주의할 점 : dp[i][j]는 i번째 집까지 칠했을 때, i번째 집을 j번 색으로 칠하는 경우의 최소 비용이다.
 *               마지막 집의 세 가지 색 중 최솟값을 정답으로 선택한다.
 */
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[][] costs = new int[n][3];
        int[][] dp=new int[n][3];
        for (int i = 0; i < n; i++) {
            StringTokenizer st=new StringTokenizer(br.readLine());
            for(int j=0;j<3;j++) {
            	costs[i][j]=Integer.parseInt(st.nextToken());
            }
        }
        dp[0][0]=costs[0][0];
        dp[0][1]=costs[0][1];
        dp[0][2]=costs[0][2];
        for(int i=1;i<n;i++) {
        	for(int j=0;j<3;j++) {
        		dp[i][0] = Math.min(dp[i-1][1], dp[i-1][2]) + costs[i][0];
        		dp[i][1] = Math.min(dp[i-1][0], dp[i-1][2]) + costs[i][1];
        		dp[i][2] = Math.min(dp[i-1][0], dp[i-1][1]) + costs[i][2];
        	}
        }
        int min=Integer.MAX_VALUE;
        for(int i=0;i<3;i++) {
        	if(dp[n-1][i]<min) {
        		min=dp[n-1][i];
        	}
        }
        System.out.println(min);
        
   }
}