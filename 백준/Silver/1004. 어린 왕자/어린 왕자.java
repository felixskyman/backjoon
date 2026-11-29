import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());

        for (int i = 0; i < T; i++) {
            int answer = 0;

            StringTokenizer st = new StringTokenizer(br.readLine());

            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());

            int N = Integer.parseInt(br.readLine());

            for (int j = 0; j < N; j++) {
                StringTokenizer a = new StringTokenizer(br.readLine());

                int cx = Integer.parseInt(a.nextToken());
                int cy = Integer.parseInt(a.nextToken());
                int r = Integer.parseInt(a.nextToken());

                boolean start = (x1-cx)*(x1-cx) + (y1-cy)*(y1-cy) < r*r;
                boolean end = (x2-cx)*(x2-cx) + (y2-cy)*(y2-cy) < r*r;

                if (start != end) {
                    answer++;
                }
            }

            System.out.println(answer);
        }
    }
}