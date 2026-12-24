import java.io.*;
import java.util.*;

public class Main {
	static boolean[][] visited;
	static StringBuilder sb;
	static int n,m,k;
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        StringTokenizer st=new StringTokenizer(br.readLine());
        sb=new StringBuilder();
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        int[][] arr=new int[n][m];
        visited=new boolean[n][m];
        for(int i=0;i<n;i++) {
        	StringTokenizer value=new StringTokenizer(br.readLine());
        	for(int j=0;j<m;j++) {
        		arr[i][j]=Integer.parseInt(value.nextToken());
        		if(i==0 || i==n-1 || j==0 || j==m-1) {
        			pq.add(new int[] {arr[i][j], i, j});
        			visited[i][j] = true;
        		}
        	}
        }
        k=Integer.parseInt(br.readLine());
        while(k-- > 0) {
            int[] cur = pq.poll();

            int x = cur[1];
            int y = cur[2];

            sb.append(x + 1).append(" ").append(y + 1).append("\n");

            for(int i = 0; i < 4; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];

                if(nx < 0 || nx >= n || ny < 0 || ny >= m) {
                    continue;
                }

                if(!visited[nx][ny]) {
                    visited[nx][ny] = true;
                    pq.add(new int[] {arr[nx][ny], nx, ny});
                }
            }
        }
        System.out.println(sb);
    }
}