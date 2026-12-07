import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringBuilder sb = new StringBuilder();
        Stack<Integer> stack = new Stack<>();

        int num = Integer.parseInt(br.readLine());

        int[] list = new int[num];

        for (int i = 0; i < num; i++) {
            list[i] = Integer.parseInt(br.readLine());
        }

        int start = 0;
        int a = 1;

        while (start < num) {

            if (!stack.isEmpty() && stack.peek() == list[start]) {

                stack.pop();
                start++;
                sb.append("-\n");

            } else {

                if (a > num) {
                    System.out.println("NO");
                    return;
                }

                stack.push(a);
                sb.append("+\n");
                a++;
            }
        }

        System.out.println(sb);
    }
}