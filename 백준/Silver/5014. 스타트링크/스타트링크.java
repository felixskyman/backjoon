import java.io.*;
import java.util.*;

public class Main {
    static int f,s,g,u,d;
    static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        f = Integer.parseInt(st.nextToken());   //층의 개수
        s = Integer.parseInt(st.nextToken());   //강호가 현재 있는 층
        g = Integer.parseInt(st.nextToken());	//스타트링크가 있는 층
        u = Integer.parseInt(st.nextToken());	//위로 몇층
        d = Integer.parseInt(st.nextToken());	//아래로 몇층
        visited=new boolean[f+1];
        bfs(s);
    }
    private static void bfs(int start) {
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{start, 0});
        visited[start]=true;               
        while (!queue.isEmpty()) {
            int[] current = queue.poll();

            int floor = current[0];
            int count = current[1];


            if (floor == g) {
                System.out.println(count);
                return;
            }
            int up = floor + u;
            int down = floor - d;
            
            if (up <= f && !visited[up]) {
                visited[up] = true;
                queue.add(new int[]{up, count + 1});
            }

            if (down >= 1 && !visited[down]) {
                visited[down] = true;
                queue.add(new int[]{down, count + 1});
            }

        }
        System.out.println("use the stairs");
    }
}