import java.io.*;
import java.util.*;

public class Main {
	static int n,m;
	static int answer=Integer.MAX_VALUE;
	static ArrayList<int[]> house= new ArrayList<>();
	static ArrayList<int[]> chi= new ArrayList<>();
	static ArrayList<int[]> sel= new ArrayList<>();	
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        n=Integer.parseInt(st.nextToken());
        m=Integer.parseInt(st.nextToken());
        int[][] arr=new int[n][n];
        for(int i=0;i<n;i++) {
        	st=new StringTokenizer(br.readLine());
        	for(int j=0;j<n;j++) {
        		arr[i][j]=Integer.parseInt(st.nextToken());
        		if(arr[i][j]==1) {
        			house.add(new int[] {i,j});
        		}
        		if(arr[i][j]==2) {
        			chi.add(new int[] {i,j});
        		}
        	}
        }
        dfs(0,0);
        System.out.println(answer);
	}

	private static void dfs(int start, int count) {
		if(count==m) {
			int sum=0;
			for(int i=0;i<house.size();i++) {
                int min = Integer.MAX_VALUE;

                int hx = house.get(i)[0];
                int hy = house.get(i)[1];

                for (int j = 0; j < sel.size(); j++) {

                    int cx = sel.get(j)[0];
                    int cy = sel.get(j)[1];

                    int distance = Math.abs(hx - cx)
                                 + Math.abs(hy - cy);

                    min = Math.min(min, distance);
                }

                sum += min;
            }
            answer = Math.min(answer, sum);
			return;
		}
	    for (int i = start; i < chi.size(); i++) {
	        sel.add(chi.get(i));
	        dfs(i + 1, count + 1);
	        sel.remove(sel.size() - 1);
	    }
	}
}