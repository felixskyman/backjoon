import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n=Integer.parseInt(br.readLine());
		Stack<int[]> stack = new Stack<>();
		int answer=0;
		for(int i=0;i<n;i++) {
			StringTokenizer st=new StringTokenizer(br.readLine());
			int t = Integer.parseInt(st.nextToken());
            if (t == 1) {
                int a = Integer.parseInt(st.nextToken());
                int b = Integer.parseInt(st.nextToken());
                stack.push(new int[]{a, b});
            }
            if (!stack.isEmpty()) {
                int[] arr = stack.peek();
                arr[1]--;
                if (arr[1] == 0) {
                    answer += arr[0];
                    stack.pop();
                }
            }
        }
        System.out.println(answer);
    }
}