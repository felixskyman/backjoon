import java.io.*;
import java.util.*;

public class Main {
	static int start,end,min;
	static int dist[];
	static ArrayList<int[]>[] graph;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int m=Integer.parseInt(br.readLine());
        graph=new ArrayList[n+1];
        dist=new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        for(int i=0;i<=n;i++) {
        	graph[i]=new ArrayList<>();
        }
        for(int i=0;i<m;i++) {
        	StringTokenizer st=new StringTokenizer(br.readLine());
        	int a=Integer.parseInt(st.nextToken());
        	int b=Integer.parseInt(st.nextToken());
        	int cost=Integer.parseInt(st.nextToken());
        	
        	graph[a].add(new int[] {b,cost});
        }
        StringTokenizer st=new StringTokenizer(br.readLine());
        start=Integer.parseInt(st.nextToken());
        end=Integer.parseInt(st.nextToken());
        dij(start);
        System.out.println(dist[end]);
    }
	private static void dij(int city) {
		PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
		pq.add(new int[]{city, 0});
		dist[city] = 0;
		while(!pq.isEmpty()) {
			int current[]=pq.poll();
			int s=current[0];
			int c=current[1];
		    if (c > dist[s]) continue;
			for(int[] next : graph[s]) {
			    int nextCity = next[0];
			    int cost = next[1];
			    if (c + cost < dist[nextCity]) {
			        dist[nextCity] = c + cost;
			        pq.add(new int[]{nextCity, c + cost});
			    }
			}
		}
	}
}