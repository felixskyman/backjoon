import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int min = n % 3 == 0 ? n / 3 : Integer.MAX_VALUE;

        int min2 = n % 5 == 0 ? n / 5 : Integer.MAX_VALUE;

        int min3 = Integer.MAX_VALUE;
        
        for(int i=n/5;i>0;i--) {
        	int remain=(n-5*i);
        	if(remain%3==0) {
        		min3=i+remain/3;
        		break;
        	}
        }

        int rmin = Math.min(min, Math.min(min2, min3));

        if (rmin == Integer.MAX_VALUE) {
            rmin = -1;
        }
        System.out.println(rmin);
	}
}
