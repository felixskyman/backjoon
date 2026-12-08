import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        HashSet<Integer> hashset = new HashSet<Integer>();

        int m = Integer.parseInt(br.readLine());

        for (int i = 0; i < m; i++) {

            StringTokenizer st = new StringTokenizer(br.readLine());
            String order = st.nextToken();

            if (order.equals("add")) {
                int x = Integer.parseInt(st.nextToken());
                hashset.add(x);

            } else if (order.equals("remove")) {
                int x = Integer.parseInt(st.nextToken());
                hashset.remove(x);

            } else if (order.equals("check")) {
                int x = Integer.parseInt(st.nextToken());

                if (hashset.contains(x)) {
                    sb.append("1\n");
                } else {
                    sb.append("0\n");
                }

            } else if (order.equals("toggle")) {
                int x = Integer.parseInt(st.nextToken());

                if (hashset.contains(x)) {
                    hashset.remove(x);
                } else {
                    hashset.add(x);
                }

            } else if (order.equals("all")) {
                for (int j = 1; j <= 20; j++) {
                    hashset.add(j);
                }

            } else {
                hashset.clear();
            }
        }

        System.out.print(sb);
    }
}