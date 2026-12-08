import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        ArrayList<String> list=new ArrayList<String>();
        int n=Integer.parseInt(br.readLine());
        StringTokenizer st=new StringTokenizer(br.readLine());
        int[][] time=new int[n][2];
        for(int i=0;i<n;i++) {
        	time[i][0]=Integer.parseInt(st.nextToken());
        	time[i][1]=i+1;
        }
        Arrays.sort(time, (a, b) -> Integer.compare(a[0], b[0]));
        int sum = 0;
        int answer = 0;

        for (int i = 0; i < n; i++) {
            sum += time[i][0];
            answer += sum;
        }
        System.out.println(answer);
    }
}