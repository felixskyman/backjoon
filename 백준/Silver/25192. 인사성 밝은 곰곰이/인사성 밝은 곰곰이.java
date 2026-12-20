import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		HashSet<String> hashset=new HashSet<String>();
		int n=Integer.parseInt(br.readLine());
		int answer=0;
		for(int i=0;i<n;i++) {
			String name=br.readLine();
			if(name.equals("ENTER")) {
				hashset.clear();
			}else {
				if(hashset.add(name)) {
					answer++;
				}
			}
		}
		System.out.println(answer);
	}
}

