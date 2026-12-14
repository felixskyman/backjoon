
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        int n = Integer.parseInt(br.readLine());

        int[] fruits = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            fruits[i] = Integer.parseInt(st.nextToken());
        }

        int[] arr = new int[10];
        int kinds = 0;

        int left = 0;
        int best = 0;

        for (int right = 0; right < n; right++) {

            if (arr[fruits[right]]++ == 0) {
                kinds++;
            }

            while (kinds > 2) {
                if (--arr[fruits[left++]] == 0) {
                    kinds--;
                }
            }

            best = Math.max(best, right - left + 1);
        }

        System.out.println(best);
    }
}
