import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());   // 표의 크기 (n x n)
        int m = Integer.parseInt(st.nextToken());   // 쿼리 개수

        int w = n + 1;                              // 한 행의 길이 (0열 포함)
        int[] dp = new int[w * w];                  // (i, j) -> i * w + j

        for (int i = 1; i <= n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 1; j <= n; j++) {
                int value = Integer.parseInt(st.nextToken());
                dp[i * w + j] = value
                        + dp[(i - 1) * w + j]       // 위
                        + dp[i * w + (j - 1)]       // 왼쪽
                        - dp[(i - 1) * w + (j - 1)];// 겹친 부분
            }
        }

        for (int q = 0; q < m; q++) {
            st = new StringTokenizer(br.readLine());
            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());

            int sum = dp[x2 * w + y2]
                    - dp[(x1 - 1) * w + y2]
                    - dp[x2 * w + (y1 - 1)]
                    + dp[(x1 - 1) * w + (y1 - 1)];
            sb.append(sum).append('\n');
        }

        System.out.print(sb);
    }
}