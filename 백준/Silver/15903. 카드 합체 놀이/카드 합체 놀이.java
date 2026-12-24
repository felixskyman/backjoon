import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PriorityQueue<Long> pq = new PriorityQueue<>();
        StringTokenizer st=new StringTokenizer(br.readLine());
        int n=Integer.parseInt(st.nextToken());
        int m=Integer.parseInt(st.nextToken());
        long sum;
        long answer = 0;
        StringTokenizer input=new StringTokenizer(br.readLine());
        for(int i=0;i<n;i++) {
        	long num = Long.parseLong(input.nextToken());
        	pq.add(num);
        }
        for(int i=0;i<m;i++) {
        	sum=pq.poll()+pq.poll();
        	pq.add(sum);
        	pq.add(sum);
        }
        for(long a:pq) {
        	answer+=a;
        }
        System.out.println(answer);
    }
}	
