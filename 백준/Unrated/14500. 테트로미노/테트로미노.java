import java.io.*;
import java.util.*;

public class Main {
	static int[] dx = {-1, 1, 0, 0};
	static int[] dy = {0, 0, -1, 1};
	static boolean[][] visited;
	static int[][] arr;
	static int answer = 0;
	static int n, m;
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		n = Integer.parseInt(st.nextToken());
		m = Integer.parseInt(st.nextToken());
		arr = new int[n][m];
		visited = new boolean[n][m];
		for (int i = 0; i < n; i++) {
			StringTokenizer num = new StringTokenizer(br.readLine());
			for (int j = 0; j < m; j++) {
				arr[i][j] = Integer.parseInt(num.nextToken());
			}
		}
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				visited[i][j] = true;
				dfs(i, j, 1, arr[i][j]);
				visited[i][j] = false;
				tShape(i, j);
			}
		}
		System.out.println(answer);
	}

	private static void dfs(int i, int j, int depth, int sum) {
		if (depth == 4) {
			answer = Math.max(answer, sum);
			return;
		}

		for (int d = 0; d < 4; d++) {
			int nx = i + dx[d];
			int ny = j + dy[d];

			if (nx < 0 || ny < 0 || nx >= n || ny >= m) continue;
			if (visited[nx][ny]) continue;

			visited[nx][ny] = true;
			dfs(nx, ny, depth + 1, sum + arr[nx][ny]);
			visited[nx][ny] = false;
		}
	}
	private static void tShape(int i, int j) {
		int sum = arr[i][j];
		int cnt = 0;
		int min = Integer.MAX_VALUE;

		for (int d = 0; d < 4; d++) {
			int nx = i + dx[d];
			int ny = j + dy[d];

			if (nx < 0 || ny < 0 || nx >= n || ny >= m) continue;

			sum += arr[nx][ny];
			min = Math.min(min, arr[nx][ny]);
			cnt++;
		}

		if (cnt < 3) return;          
		if (cnt == 4) sum -= min;     
		answer = Math.max(answer, sum);
	}
}