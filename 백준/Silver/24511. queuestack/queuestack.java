import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        Deque<Integer> queue = new ArrayDeque<Integer>();
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());

        int[] arra = new int[n];
        int[] arrb = new int[n];

        StringTokenizer a = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            arra[i] = Integer.parseInt(a.nextToken());
        }

        StringTokenizer b = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            arrb[i] = Integer.parseInt(b.nextToken());
        }

        for (int i = n - 1; i >= 0; i--) {
            if (arra[i] == 0) {
                queue.addLast(arrb[i]);
            }
        }

        int m = Integer.parseInt(br.readLine());
        StringTokenizer c = new StringTokenizer(br.readLine());

        for (int i = 0; i < m; i++) {
            int num = Integer.parseInt(c.nextToken());

            if (queue.isEmpty()) {
                sb.append(num).append(" ");
            } else {
                queue.addLast(num);
                sb.append(queue.removeFirst()).append(" ");
            }
        }

        System.out.println(sb);
    }
}