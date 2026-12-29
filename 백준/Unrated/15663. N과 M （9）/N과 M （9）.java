import java.io.*;
import java.util.*;

public class Main {
	static int n,m;
	static String s;
	static int[] arr;
	static int[] result;
	static boolean[] visited;
	static StringBuilder sb;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        n=Integer.parseInt(st.nextToken());
        m=Integer.parseInt(st.nextToken());
        arr = new int[n];
        visited = new boolean[n];
        result = new int[m];
        st=new StringTokenizer(br.readLine());
        for(int i=0;i<n;i++) {
        	arr[i]=Integer.parseInt(st.nextToken());
        }
        sb=new StringBuilder();
        Arrays.sort(arr);
        dfs(0);
        System.out.println(sb);
    }
	private static void dfs(int depth) {
		if(depth==m ) {
			for(int i=0;i<m;i++) {
				sb.append(result[i]).append(" ");
			}
			sb.append("\n");
			return;
		}
		for(int i=0;i<n;i++) {
            if (visited[i]) {
                continue;
            }
            if (i > 0 && arr[i] == arr[i - 1]&& !visited[i - 1]) {
            	continue;
            }
            visited[i] = true;
            result[depth] = arr[i];
            dfs(depth + 1);
            visited[i] = false;
		}
	}
}