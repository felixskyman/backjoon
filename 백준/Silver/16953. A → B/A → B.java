import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
	static int answer = Integer.MAX_VALUE;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        dfs(a,b,1);
        if(answer==Integer.MAX_VALUE) {
        	System.out.println(-1);
        }else {
        	System.out.println(answer);
        }
    }

    static void dfs(long start, long end, int count) {
    	if(start>end) {
    		return;
    	}
    	if(start==end) {
    		answer=Math.min(answer, count);
    		return;
    	}
    	dfs(start*2,end,count+1);
    	dfs(start*10+1,end,count+1);
    }
}
