import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int m = Integer.parseInt(br.readLine());
        String s = br.readLine();
        int count = 0;
        int patternCount = 0;
        for (int i = 0; i < m - 2; i++) {
            if (s.charAt(i) == 'I' &&
                s.charAt(i + 1) == 'O' &&
                s.charAt(i + 2) == 'I') {
                patternCount++;
                if (patternCount >= n) {
                    count++;
                }
                i++;
            } else {
                patternCount = 0;
            }
        }
        System.out.println(count);
    }
}
