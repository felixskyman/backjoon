/*
 * [1476] 날짜 계산 (실버5)
 * 1. 문제 요약 :  준규가 사는 나라는 우리가 사용하는 연도와 다른 방식을 이용한다. 
 * 				준규가 사는 나라에서는 수 3개를 이용해서 연도를 나타낸다. 각각의 수는 지구, 태양, 그리고 달을 나타낸다.
 * 2. 핵심 아이디어 :  
 * 3. 주요 메서드 / 자료구조 :  
 * 4. 시간 복잡도 : O(1) 최소공배수인 7980까지 탐색
 * 5. 주의할 점 : 
 */


import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        int E=Integer.parseInt(st.nextToken());
        int S=Integer.parseInt(st.nextToken());
        int M=Integer.parseInt(st.nextToken());
        int num=0;
        int e=0,s=0,m=0;
        while (true) {
            if (e == E && s == S && m == M) break;

            e++;
            s++;
            m++;

            if (e > 15) e = 1;
            if (s > 28) s = 1;
            if (m > 19) m = 1;

            num++;
        }
        System.out.println(num);
    }
}