import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());

        ArrayDeque<Character> deque = new ArrayDeque<>();
        ArrayDeque<Integer> history = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int op = Integer.parseInt(st.nextToken());

            if (op == 1) {                               
                deque.addLast(st.nextToken().charAt(0));
                history.push(1);
            } else if (op == 2) {                        
                deque.addFirst(st.nextToken().charAt(0));
                history.push(2);
            } else {                                     
                if (!history.isEmpty()) {
                    int last = history.pop();
                    if (last == 1) deque.pollLast();     
                    else deque.pollFirst();              
                }
            }
        }

        if (deque.isEmpty()) {
            System.out.println(0);
        } else {
            for (char c : deque) sb.append(c);
            System.out.println(sb);
        }
    }
}