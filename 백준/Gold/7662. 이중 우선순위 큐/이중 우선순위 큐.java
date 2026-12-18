import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int k = Integer.parseInt(br.readLine().trim());
            TreeMap<Integer, Integer> map = new TreeMap<>();   // 값 -> 개수
            for (int i = 0; i < k; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                char op = st.nextToken().charAt(0);
                int n = Integer.parseInt(st.nextToken());
                if (op == 'I') {
                    map.merge(n, 1, Integer::sum);             
                } else {
                    if (map.isEmpty()) {
                    	continue;
                    }
                    int key = (n == 1) ? map.lastKey() : map.firstKey();
                    int cnt = map.get(key);
                    if (cnt == 1) {
                    	map.remove(key);
                    }else {
                    	map.put(key, cnt - 1);
                    }
                }
            }

            if (map.isEmpty()) sb.append("EMPTY\n");
            else sb.append(map.lastKey()).append(' ').append(map.firstKey()).append('\n');
        }

        System.out.print(sb);
    }
}