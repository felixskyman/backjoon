/*
 * [1436] 영화감독 숌 (실버5)
 *
 * 1. 문제 요약 : 숌이 만든 N번째 영화의 제목에 들어간 수를 출력하는 프로그램을 작성
 * 2. 핵심 아이디어 : 666부터 N이 될때까지 ++
 * 3. 주요 메서드 / 자료구조 : while
 * 4. 시간 복잡도 :O(M) (M은 N번째 종말의 숫자까지 탐색한 범위)
 * 5. 주의할 점 : 
 */


import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int s = Integer.parseInt(br.readLine());
        int count=0;
        int num=666;
        while(count!=s) {
        	if(Integer.toString(num).contains("666")) {
        		count++;
        	}
        	num++;
        }
        System.out.println(num-1);
    }
}