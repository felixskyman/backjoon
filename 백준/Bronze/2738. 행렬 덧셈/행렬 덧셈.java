import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer size=new StringTokenizer(br.readLine());
        int n=Integer.parseInt(size.nextToken());
        int m=Integer.parseInt(size.nextToken());
        int[][] matrix=new int[n][m];
        for(int z=0;z<2;z++) {
        	for(int i=0;i<n;i++) {
            	StringTokenizer st=new StringTokenizer(br.readLine());
            	for(int j=0;j<m;j++) {
            		matrix[i][j]+=Integer.parseInt(st.nextToken());
            	}
            }
        }
        for(int i=0;i<n;i++) {
        	for(int j=0;j<m;j++) {
        		System.out.print(matrix[i][j]+" ");
        	}
        	System.out.println();
        }
    }
}