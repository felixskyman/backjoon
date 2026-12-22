import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );
        int n = Integer.parseInt(br.readLine());
        int[] arr = new int[n+1];
        int[] answer = new int[n+1];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i=1; i<=n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        for(int i=n; i>=1; i--) {
            int next = i + arr[i] + 1;
            if(next > n) {
                answer[i] = 1;
            } else {
                answer[i] = answer[next] + 1;
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i=1; i<=n; i++) {
            sb.append(answer[i]).append(" ");
        }
        System.out.println(sb);
    }
}