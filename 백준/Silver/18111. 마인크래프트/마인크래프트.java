import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        int[][] arr = new int[n][m];
        for (int i = 0; i < n; i++) {
            StringTokenizer h = new StringTokenizer(br.readLine());
            for (int j = 0; j < m; j++) {
                arr[i][j] = Integer.parseInt(h.nextToken());
            }
        }
        int minTime = Integer.MAX_VALUE;
        int bestHeight = 0;
        for (int height = 0; height <= 256; height++) {
            int time = 0;
            int brock = b;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if (arr[i][j] > height) {
                        int diff = arr[i][j] - height;
                        time += diff * 2;
                        brock += diff;
                    } else if (arr[i][j] < height) {
                        int diff = height - arr[i][j];
                        time += diff;
                        brock -= diff;
                    }
                }
            }
            if (brock < 0) {
                continue;
            }
            if (time < minTime || (time == minTime && height > bestHeight)) {
                minTime = time;
                bestHeight = height;
            }
        }

        System.out.println(minTime + " " + bestHeight);
    }
}