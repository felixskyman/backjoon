import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int[][] bmi=new int[n][2];       
        for(int i=0;i<n;i++) {
        	StringTokenizer st=new StringTokenizer(br.readLine());
        	bmi[i][0]=Integer.parseInt(st.nextToken());
        	bmi[i][1]=Integer.parseInt(st.nextToken());
        }
        Arrays.sort(bmi, (a, b) -> {
            if(a[1] == b[1]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });
        for(int[] a : bmi) {
            System.out.println(a[0] + " " + a[1]);
        }
        
	}
}