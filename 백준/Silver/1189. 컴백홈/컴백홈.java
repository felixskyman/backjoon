/*
 * [1189] 컴백홈 (실버1)
 * 1. 문제 요약 : R x C 맵에 못가는 부분이 주어지고 거리 K가 주어지면 한수가 집까지도 도착하는 경우 중 거리가 K인 가짓수를 구함
 * 2. 핵심 아이디어 : dfs를 통한 재귀함수 호출로 K거리와 같은 경우의 수를 더한다
 * 3. 주요 메서드 / 자료구조 : BufferedReader,StringTokenizer/dfs
 * 4. 시간 복잡도 : O(4^(R×C))
 * 5. 주의할 점 : 
 */
import java.io.*;
import java.util.*;

public class Main {
	static boolean[][] visited;
	static int[] dx= {-1,1,0,0};
	static int[] dy= {0,0,-1,1};
	static int[] start;
	static int[] end;
	static String[][] arr;
	static int r;
	static int c;
	static int answer=0;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        r=Integer.parseInt(st.nextToken());
        c=Integer.parseInt(st.nextToken());
        int k=Integer.parseInt(st.nextToken());
        arr=new String[r][c];
        visited=new boolean[r][c];
        for(int i=0;i<r;i++) {
        	String str = br.readLine();
        	for(int j=0;j<c;j++) {
        		arr[i][j] = String.valueOf(str.charAt(j));
        	}
        }
        start = new int[]{r-1, 0};
        end = new int[]{0, c-1};
        dfs(r-1,0,k,0);
        System.out.println(answer);
   }
	private static void dfs(int x, int y, int k, int count) {
		if(x==end[0] && y==end[1]) {
			if(k-1==count) {
				answer++;
			}
			return;
		}
		visited[x][y]=true;
		for(int i=0;i<4;i++) {
			int nx=x+dx[i];
			int ny=y+dy[i];
			
			if (nx < 0 || nx >= r || ny < 0 || ny >= c || arr[nx][ny].equals("T")) {
			    continue;
			}
			if (!visited[nx][ny]) {
                dfs(nx, ny,k,count+1);
            }
		}
		visited[x][y] = false;
	}
}