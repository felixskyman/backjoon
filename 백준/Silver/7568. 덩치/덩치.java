import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int[][] bmi=new int[n][2];
        int[] answer=new int[n];
        for(int i=0;i<n;i++) {
        	StringTokenizer st=new StringTokenizer(br.readLine());
        	bmi[i][0]=Integer.parseInt(st.nextToken());
        	bmi[i][1]=Integer.parseInt(st.nextToken());
        }
        for(int i=0;i<n;i++) {
        	for(int j=0;j<n;j++) {
        		if(j==i) {
        			continue;
        		}
        		if(bmi[j][0]>bmi[i][0]&&bmi[j][1]>bmi[i][1]) {
        			answer[i]++;
        		}
        	}
        }
        for(int a: answer) {
        	System.out.println(a+1);
        }
	}
}