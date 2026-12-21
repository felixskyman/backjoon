import java.io.*;
import java.util.*;

public class Main {
    static boolean[] visited;
    static ArrayList<Integer>[] graph;
    static int[] distance;
    static int a, b, n;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        a = Integer.parseInt(st.nextToken());
        b = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(br.readLine());
        visited = new boolean[n+1];
        distance = new int[n+1];
        graph = new ArrayList[n+1];
        for(int i=1; i<=n; i++) {
            graph[i] = new ArrayList<>();
        }
        for(int i=0; i<m; i++) {
            StringTokenizer real = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(real.nextToken());
            int y = Integer.parseInt(real.nextToken());

            graph[x].add(y);
            graph[y].add(x);
        }
        bfs(a);
        System.out.println(visited[b] ? distance[b] : -1);
    }

    private static void bfs(int start) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        visited[start] = true;
        while(!queue.isEmpty()) {
            int current = queue.poll();
            if(current == b) {
                return;
            }
            for(int next : graph[current]) {
                if(!visited[next]) {
                    visited[next] = true;
                    distance[next] = distance[current] + 1;
                    queue.add(next);
                }
            }
        }
    }
}
