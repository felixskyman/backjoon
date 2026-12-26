import java.io.*;
import java.util.*;

public class Main {
    static int n, x, y, ex, ey;
    static boolean[][] visited;
    static int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
    static int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        for (int i = 0; i < t; i++) {
            n = Integer.parseInt(br.readLine());
            visited = new boolean[n][n];
            StringTokenizer coor = new StringTokenizer(br.readLine());
            x = Integer.parseInt(coor.nextToken());
            y = Integer.parseInt(coor.nextToken());
            StringTokenizer end = new StringTokenizer(br.readLine());
            ex = Integer.parseInt(end.nextToken());
            ey = Integer.parseInt(end.nextToken());
            bfs(x, y);
        }
        System.out.print(sb);
    }
    private static void bfs(int x, int y) {
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{x, y, 0});
        visited[x][y] = true;
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int cx = current[0];
            int cy = current[1];
            int count = current[2];
            if (cx == ex && cy == ey) {
                sb.append(count).append('\n');
                return;
            }
            for (int i = 0; i < 8; i++) {
                int nx = cx + dx[i];
                int ny = cy + dy[i];
                if (nx < 0 || nx >= n || ny < 0 || ny >= n) {
                    continue;
                }
                if (!visited[nx][ny]) {
                    visited[nx][ny] = true;
                    queue.add(new int[]{nx, ny, count + 1});
                }
            }
        }
    }
}