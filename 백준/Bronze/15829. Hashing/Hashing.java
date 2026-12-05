import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));	
        int L = Integer.parseInt(br.readLine());
        String s = br.readLine();

        long hash = 0;
        long pow = 1;
        long M = 1234567891;

        for (int i = 0; i < L; i++) {
            int r = s.charAt(i) - 'a' + 1;

            hash = (hash + r * pow) % M;
            pow = (pow * 31) % M;
        }

        System.out.println(hash);
    }
}
