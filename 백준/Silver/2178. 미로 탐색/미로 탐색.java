import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int[][]maze=new int[n][m];
        int count=0;
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        Queue<int[]> queue=new LinkedList<>();
        for(int i=0;i<n;i++) {
        	String mazes=br.readLine();
        	for(int j=0;j<m;j++) {
        		maze[i][j]=mazes.charAt(j	)-'0';
        	}
        }
        queue.add(new int[]{0, 0});
        while(!queue.isEmpty()) {
        	int[] current=queue.poll();
        	for(int i=0;i<4;i++) {
        		int nx=current[0]+dx[i];
        		int ny=current[1]+dy[i];
        		if (nx >= 0 && nx < n && ny >= 0 && ny < m) {
                    if (maze[nx][ny] == 1) {
                        maze[nx][ny] = maze[current[0]][current[1]] + 1;
                        queue.add(new int[]{nx, ny});
                    }
                }
        	}
        }
        System.out.println(maze[n - 1][m - 1]);
	}
}
