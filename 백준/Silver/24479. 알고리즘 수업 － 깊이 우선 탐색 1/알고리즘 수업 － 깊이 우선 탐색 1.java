import java.io.*;
import java.util.*;

public class Main {
    static boolean[] visited;
    static int[] visitOrder;
    static ArrayList<Integer>[] graph;
    static int count = 1;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int r = Integer.parseInt(st.nextToken());

        visited = new boolean[n + 1];
        visitOrder = new int[n + 1];
        graph = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());

            graph[u].add(v);
            graph[v].add(u);
        }
        for (int i = 1; i <= n; i++) {
            Collections.sort(graph[i]);
        }

        dfs(r);

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= n; i++) {
            sb.append(visitOrder[i]).append('\n');
        }

        System.out.print(sb);
    }

    static void dfs(int start) {
        visited[start] = true;
        visitOrder[start] = count++;

        for (int next : graph[start]) {
            if (!visited[next]) {
                dfs(next);
            }
        }
    }
}