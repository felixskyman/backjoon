import java.io.*;
import java.util.*;

public class Main {

    static int n;
    static int[][] matrix;
    static boolean[][] visited;
    static int count;

    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        n = Integer.parseInt(br.readLine());
        matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            String str = br.readLine();

            for (int j = 0; j < n; j++) {
                matrix[i][j] = str.charAt(j) - '0';
            }
        }

        visited = new boolean[n][n];
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (matrix[i][j] == 1 && !visited[i][j]) {
                    count = 0;
                    dfs(i, j);
                    list.add(count);
                }
            }
        }

        Collections.sort(list);

        System.out.println(list.size());

        for (int num : list) {
            System.out.println(num);
        }
    }

    static void dfs(int x, int y) {

        visited[x][y] = true;
        count++;

        for (int i = 0; i < 4; i++) {

            int nx = x + dx[i];
            int ny = y + dy[i];

            if (nx < 0 || nx >= n || ny < 0 || ny >= n) {
                continue;
            }

            if (!visited[nx][ny] && matrix[nx][ny] == 1) {
                dfs(nx, ny);
            }
        }
    }
}
