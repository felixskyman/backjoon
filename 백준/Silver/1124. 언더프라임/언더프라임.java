/*
 * [1124] 언더프라임 (실버1)
 * 1. 문제 요약 : 자연수 X를 소인수분해하면, 곱해서 X가 되는 소수의 목록을 얻을 수 있다
 * 			   두 정수 A와 B가 주어졌을 때, A보다 크거나 같고, B보다 작거나 같은 정수 중에서 언더프라임인 것의 개수
 * 2. 핵심 아이디어 : 소인수 분해후 한번더 소수인지 확인
 * 3. 주요 메서드 / 자료구조 : 
 * 4. 시간 복잡도 : O(b-a+1)
 * 5. 주의할 점 : 언더프라임 개수뿐만이아니라 개수내의 수가 소수인지도 판별해야함
 */

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int answer = 0;

        for (int i = n; i <= m; i++) {
            int num = i;
            int count = 0;

            for (int j = 2; j * j <= num; j++) {
                while (num % j == 0) {
                    count++;
                    num /= j;
                }
            }

            if (num > 1) {
                count++;
            }
            boolean prime = true;

            if (count < 2) {
                prime = false;
            } else {
                for (int j = 2; j * j <= count; j++) {
                    if (count % j == 0) {
                        prime = false;
                        break;
                    }
                }
            }

            if (prime) {
                answer++;
            }
        }

        System.out.println(answer);
    }
}
