import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(Collections.reverseOrder());
        StringBuilder sb=new StringBuilder();
        int n=Integer.parseInt(br.readLine());
        for(int i=0;i<n;i++) {
        	int x=Integer.parseInt(br.readLine());
        	if(x==0 && minHeap.isEmpty()) {
        		sb.append(0+"\n");
        	}else if(x==0 && !minHeap.isEmpty()){
        		sb.append(minHeap.poll()+"\n");
        	}else {
        		minHeap.offer(x);
        	}
        }
        System.out.println(sb);
    }
}
