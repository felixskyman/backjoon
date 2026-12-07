import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine());

        for (int tc = 0; tc < t; tc++) {

            int n = Integer.parseInt(br.readLine());

            StringTokenizer st = new StringTokenizer(br.readLine());

            String[] mbti = new String[32];
            HashMap<String, Integer> map = new HashMap<>();

            int size = 0;
            boolean zero = false;

            for (int i = 0; i < n; i++) {

                String s = st.nextToken();

                int cnt = map.getOrDefault(s, 0) + 1;
                map.put(s, cnt);

                if (cnt == 3) {
                    zero = true;
                }

                if (cnt <= 2) {
                    mbti[size++] = s;
                }
            }

            if (zero) {
                sb.append(0).append('\n');
                continue;
            }

            int min = Integer.MAX_VALUE;

            for (int i = 0; i < size; i++) {
                for (int j = i + 1; j < size; j++) {
                    for (int k = j + 1; k < size; k++) {

                        int distance =
                                getDistance(mbti[i], mbti[j])
                                + getDistance(mbti[j], mbti[k])
                                + getDistance(mbti[i], mbti[k]);

                        min = Math.min(min, distance);
                    }
                }
            }

            sb.append(min).append('\n');
        }

        System.out.print(sb);
    }

    static int getDistance(String a, String b) {

        int distance = 0;

        for (int i = 0; i < 4; i++) {
            if (a.charAt(i) != b.charAt(i)) {
                distance++;
            }
        }

        return distance;
    }
}