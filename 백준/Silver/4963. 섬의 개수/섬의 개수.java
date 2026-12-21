import java.io.*;
import java.util.*;

public class Main {
    static boolean[][] visited;
    static ArrayList<Integer>[] graph;
    static int[][] arr;
    static int a, b;
    static int[] dx = {1,-1,0,0,1,1,-1,-1};
    static int[] dy = {0,0,1,-1,1,-1,1,-1};
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb=new StringBuilder();
        while(true) {
        	int answer=0;
        	StringTokenizer st=new StringTokenizer(br.readLine());
            b = Integer.parseInt(st.nextToken());
        	a = Integer.parseInt(st.nextToken());
            if(a==0 && b==0) {
            	break;
            }
            visited=new boolean[a][b];
            arr=new int[a][b];
            for(int i=0;i<a;i++) {
            	StringTokenizer map=new StringTokenizer(br.readLine());
            	for(int j=0;j<b;j++) {
            		arr[i][j]=Integer.parseInt(map.nextToken());
            	}
            }
            for(int i=0;i<a;i++) {
            	for(int j=0;j<b;j++) {
            		if(!visited[i][j] && arr[i][j]==1) {
            			answer++;
            			dfs(i,j);
            		}
            	}
            }
            sb.append(answer+"\n");
        }
        System.out.println(sb);
    }

    private static void dfs(int x,int y) {
    	visited[x][y]=true;
    	for(int i=0;i<8;i++) {
    		int nx=x+dx[i];
    		int ny=y+dy[i];
    		
    		if(nx<0 || nx>=a || ny<0 || ny>=b) {
    			continue;
    		}
    		if(!visited[nx][ny] && arr[nx][ny]==1) {
    			dfs(nx,ny);
    		}
    	}
    }
}
