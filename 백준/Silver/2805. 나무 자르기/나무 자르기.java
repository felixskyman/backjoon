import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        int n=Integer.parseInt(st.nextToken());
        int m=Integer.parseInt(st.nextToken());
        StringTokenizer woods=new StringTokenizer(br.readLine());
        int wood[]=new int[n];
        int left=1;
        int right=0;
        for(int i=0;i<n;i++) {
        	wood[i]=Integer.parseInt(woods.nextToken());
        	if(wood[i]>right) {
        		right=wood[i];
        	}
        }
        while (left <= right) {
            int mid = left + (right - left) / 2;
            long sum = 0;

            for (int i = 0; i < n; i++) {
                if (wood[i] > mid) {
                    sum += wood[i] - mid;
                }
            }

            if (sum >= m) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println(right);
    }
}
