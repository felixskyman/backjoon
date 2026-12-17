/*
 * [16928] 뱀과 사다리 게임 (골드5)
 * 1. 문제 요약 : 게임판의 상태가 주어졌을 때, 100번 칸에 도착하기 위해 주사위를 굴려야 하는 횟수의 최솟값
 * 2. 핵심 아이디어 : bfs를 이용한 최솟값 탐색
 * 3. 주요 메서드 / 자료구조 : bfs,visited 
 * 4. 시간 복잡도 : O(100)
 * 5. 주의할 점 :  
 */

import java.io.*;
import java.util.*;

public class Main {
	static boolean[] visited;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        HashMap<Integer,Integer> map=new HashMap<Integer, Integer>();
        Queue<Integer> queue=new LinkedList<Integer>();
        int n=Integer.parseInt(st.nextToken());
        int m=Integer.parseInt(st.nextToken());
        visited=new boolean[101];
        for(int i=0;i<n+m;i++) {
        	StringTokenizer ladder=new StringTokenizer(br.readLine());
        	map.put(Integer.parseInt(ladder.nextToken()), Integer.parseInt(ladder.nextToken()));
        }
        int[] dist=new int[101];
        queue.add(1);
        visited[1]=true;
        while(!queue.isEmpty()) {
        	int current=queue.poll();
        	if (current == 100) {
                break;
            }
        	
        	for(int i=1;i<=6;i++) {
        		int next=current+i;
        		if(next>100) {
        			continue;
        		}
        		if (map.containsKey(next)) {
                    next = map.get(next);
                }
        		if(!visited[next]) {
        			visited[next] = true;
                    dist[next] = dist[current] + 1;
                    queue.add(next);
        		}
        	}
        }
        System.out.println(dist[100]);
    }
}
