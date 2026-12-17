import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] a = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        long total = 0;
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(st.nextToken());
            total += a[i];
        }
        long best = 0;
        long pre = a[0];
        for (int i = 1; i <= n - 2; i++) {
            long preI = pre + a[i];
            long c1 = (total - a[0] - a[i]) + (total - preI);
            long c2 = (total - a[n - 1] - a[i]) + pre;
            long c3 = total - a[0] - a[n - 1] + a[i];
            best = Math.max(best, Math.max(c1, Math.max(c2, c3)));
            pre = preI;
        }
        System.out.println(best);
    }
}
