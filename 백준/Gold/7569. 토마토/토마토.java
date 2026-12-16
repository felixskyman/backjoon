/*
 * [7569] 토마토 (골드5)
 * 1. 문제 요약 : 토마토를 창고에 보관하는 격자모양의 상자들의 크기와 익은 토마토들과 익지 않은 토마토들의 
 * 				정보가 주어졌을 때, 며칠이 지나면 토마토들이 모두 익는지, 그 최소 일수를 구하는 프로그램을 작성
 * 2. 핵심 아이디어 : 3차원 배열을 이용해 토마토를 저장한후 bfs와 큐를 이용해 최소일수를 정함 
 * 3. 주요 메서드 / 자료구조 : 3차원 배열,bfs,queue
 * 4. 시간 복잡도 : O(H*N*M)
 * 5. 주의할 점 : 과거 다른 문제와는 다르게 단순이 왼쪽,오른쪽,위 아래 뿐만아니라 위층과 아래층에도 영향을 줌 
 */
import java.io.*;
import java.util.*;

public class Main {
    static int[] dx = {1, -1, 0, 0};
    static int[] dy = {0, 0, -1, 1};
    static int[] dz = {1, -1};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int m = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());
        int h = Integer.parseInt(st.nextToken());
        int answer = 0;
        boolean flag = false;
        Queue<int[]> queue = new LinkedList<>();
        int[][][] box = new int[h][n][m];
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < n; j++) {
                StringTokenizer tomato = new StringTokenizer(br.readLine());
                for (int z = 0; z < m; z++) {
                    box[i][j][z] = Integer.parseInt(tomato.nextToken());
                    if (box[i][j][z] == 1) {
                        queue.add(new int[]{i, j, z});
                    }
                }
            }
        }
        while (!queue.isEmpty()) {
            int current[] = queue.poll();
            for (int i = 0; i < 4; i++) {
                int nx = current[0];
                int ny = current[1] + dx[i];
                int nz = current[2] + dy[i];
                if (ny < 0 || ny >= n || nz < 0 || nz >= m) {
                    continue;
                }
                if (box[nx][ny][nz] == 0) {
                    box[nx][ny][nz] = box[current[0]][current[1]][current[2]] + 1;
                    queue.add(new int[]{nx, ny, nz});
                }
            }
            for (int i = 0; i < 2; i++) {
                int nh = current[0] + dz[i];
                if (nh < 0 || nh >= h) {
                    continue;
                }
                if (box[nh][current[1]][current[2]] == 0) {
                    box[nh][current[1]][current[2]] = box[current[0]][current[1]][current[2]] + 1;
                    queue.add(new int[]{nh, current[1], current[2]});
                }
            }
        }
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < n; j++) {
                for (int z = 0; z < m; z++) {
                    if (box[i][j][z] == 0) {
                        flag = true;
                    }
                    answer = Math.max(answer, box[i][j][z]);
                }
            }
        }
        System.out.println(flag ? -1 : answer - 1);
    }
}
