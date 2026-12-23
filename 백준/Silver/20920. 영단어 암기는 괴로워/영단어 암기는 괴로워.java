import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        HashMap<String,Integer> hashmap=new HashMap<String, Integer>();
        for(int i=0;i<n;i++) {
        	String s=br.readLine();
        	if(s.length()>=m) {
        		hashmap.put(s,hashmap.getOrDefault(s,0)+1);
        	}
        }
        ArrayList<String> list = new ArrayList<>(hashmap.keySet());
        list.sort((a, b) -> {
            if (!hashmap.get(a).equals(hashmap.get(b))) {
                return hashmap.get(b) - hashmap.get(a);
            }

            if (a.length() != b.length()) {
                return b.length() - a.length();
            }

            return a.compareTo(b);
        });
        StringBuilder sb = new StringBuilder();

        for(String a : list) {
            sb.append(a).append('\n');
        }

        System.out.print(sb);
    }
}
