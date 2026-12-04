import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        for (int i = 0; i < n; i++) {
            int correct = 0;
            String a = br.readLine();

            boolean flag = true;

            for (int j = 0; j < a.length(); j++) {
                if (a.charAt(j) == '(') {
                    correct++;
                } else {
                    correct--;
                }

                if (correct < 0) {
                    flag = false;
                    break;
                }
            }

            if (flag && correct == 0) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}