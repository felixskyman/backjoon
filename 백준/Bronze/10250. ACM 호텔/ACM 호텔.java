import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int a=Integer.parseInt(br.readLine());
        for(int i=0;i<a;i++) {
        	StringTokenizer st=new StringTokenizer(br.readLine());
        	int h=Integer.parseInt(st.nextToken());
        	int w=Integer.parseInt(st.nextToken());
        	int n=Integer.parseInt(st.nextToken());
        	int floor = (n - 1) % h + 1;
        	int room = (n - 1) / h + 1;
        	System.out.println(floor*100+room);
        }
        
    }
}