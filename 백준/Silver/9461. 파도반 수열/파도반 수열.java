import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++) {
        	int num=Integer.parseInt(br.readLine());
        	long[] arr = new long[num + 1];
        	arr[1]=1;
        	if(num>=2) {
        		arr[2]=1;
        	}
        	if(num>=3) {
        		arr[3]=1;
        	}
        	for(int j=4;j<=num;j++) {
        		arr[j]=arr[j-2]+arr[j-3];
        	}
        	sb.append(arr[num]+"\n");
        }
        System.out.println(sb);
    }
}