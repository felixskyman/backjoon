import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int size = 1 << n;
        int answer = 0;
        while (size > 1) {
            int half = size / 2;
            int row = r / half;
            int col = c / half;
            int quadrant = row * 2 + col;
            answer += quadrant * half * half;
            r %= half;
            c %= half;
            size = half;
        }
        answer += r * 2 + c;
        System.out.println(answer);
    }
}
