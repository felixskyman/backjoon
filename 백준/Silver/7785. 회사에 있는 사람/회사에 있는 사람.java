import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine());
		Set<String> set = new TreeSet<>(Collections.reverseOrder());
		for(int i=0;i<n;i++) {
			StringTokenizer st=new StringTokenizer(br.readLine());
			String name=st.nextToken();
			String order=st.nextToken();
			if(order.equals("enter")) {
				set.add(name);
			}else {
				set.remove(name);
			}
		}
		StringBuilder sb = new StringBuilder();

        for(String name : set) {
            sb.append(name).append('\n');
        }

        System.out.print(sb);
		
	}
}