import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        HashSet<Integer> hashset = new HashSet<>();
        HashMap<Integer, Integer> hashmap = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        int[] first = new int[n];
        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(st.nextToken());
            first[i] = num;
            if (hashset.add(num)) {
                list.add(num);
            }
        }
        int[] arr = list.stream()
                        .mapToInt(Integer::intValue)
                        .toArray();
        Arrays.sort(arr);
        for (int i = 0; i < arr.length; i++) {
            hashmap.put(arr[i], i);
        }
        StringBuilder sb = new StringBuilder();

        for (int a : first) {
            sb.append(hashmap.get(a)).append(" ");
        }
        System.out.println(sb);
    }
}