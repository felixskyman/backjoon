import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        long num = a % c;
        long result = 1;

        String s = Long.toBinaryString(b);

        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '1') {
                result = result * num % c;
            }

            num = num * num % c;
        }
        System.out.println(result);
	}
}