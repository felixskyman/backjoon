import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        HashMap<Integer, Integer> hashmap = new HashMap<>();

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            int a = Integer.parseInt(st.nextToken());

            if (hashmap.get(a) == null) {
                hashmap.put(a, 1);
            } else {
                hashmap.put(a, hashmap.get(a) + 1);
            }
        }

        int b = Integer.parseInt(br.readLine());

        System.out.println(hashmap.get(b) == null ? 0 : hashmap.get(b));
    }
}