/*
 * [10026] 적록색약 (골드5)
 * 1. 문제 요약 : 적록색약인 사람이 봤을 때와 아닌 사람이 봤을 때 구역의 수를 구하는 프로그램을 작성
 * 2. 핵심 아이디어 : dfs를 통해 정상인 사람이 보는 구역수를 센후 적록색약인 경우를 구한다
 * 3. 주요 메서드 / 자료구조 : dfs,visited 
 * 4. 시간 복잡도 : O(N^2)
 * 5. 주의할 점 :  
 */
import java.io.*;
import java.util.*;

public class Main {
    static int[] dx = {1, -1, 0, 0};
    static int[] dy = {0, 0, -1, 1};
    static boolean[][] visited;
    static String[][] color;
    static int n;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        color = new String[n][n];
        visited = new boolean[n][n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            String line = br.readLine();
            for (int j = 0; j < n; j++) {
                color[i][j] = String.valueOf(line.charAt(j));
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (!visited[i][j]) {
                    count++;
                    dfs(i, j, color[i][j], false);
                }
            }
        }
        int normal = count;
        visited = new boolean[n][n];
        count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (!visited[i][j]) {
                    count++;
                    dfs(i, j, color[i][j], true);
                }
            }
        }
        int colorBlind = count;
        System.out.println(normal + " " + colorBlind);
    }
    private static void dfs(int i, int j, String current,boolean isColorBlind) {
        visited[i][j] = true;
        for (int z = 0; z < 4; z++) {
            int nx = i + dx[z];
            int ny = j + dy[z];
            if (nx < 0 || nx >= n || ny < 0 || ny >= n) {
                continue;
            }
            if (visited[nx][ny]) {
                continue;
            }
            String next = color[nx][ny];
            boolean same;
            if (isColorBlind) {
                same = current.equals(next)
                    || (current.equals("R") && next.equals("G"))
                    || (current.equals("G") && next.equals("R"));
            } else {
                same = current.equals(next);
            }
            if (same) {
                dfs(nx, ny, current, isColorBlind);
            }
        }
    }
}
