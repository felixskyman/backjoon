import java.io.*;
import java.util.*;

public class Main {
    static int n, m;
    static ArrayList<Integer>[] graph;
    static int[] depth;
    static int[] count;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        graph = new ArrayList[n + 1];
        depth = new int[n + 1];
        Arrays.fill(depth, -1);
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            graph[a].add(b);
            graph[b].add(a);
        }
        bfs(1);
        int maxDepth = 0;
        for (int i = 1; i <= n; i++) {
            maxDepth = Math.max(maxDepth, depth[i]);
        }
        count = new int[maxDepth + 1];
        for (int i = 1; i <= n; i++) {
            count[depth[i]]++;
        }
        long answer = 1;
        for (int i = 0; i <= maxDepth; i++) {
            answer = answer * (count[i] + 1) % 1000000007;
        }
        answer = (answer - 1 + 1000000007) % 1000000007;
        System.out.println(answer);
    }
    static void bfs(int start) {
        Queue<Integer> queue = new LinkedList<>();
        depth[start] = 0;
        queue.add(start);
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            for (int next : graph[cur]) {
                if (depth[next] == -1) {
                    depth[next] = depth[cur] + 1;
                    queue.add(next);
                }
            }
        }
    }
}
