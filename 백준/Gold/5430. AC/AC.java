import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder answer=new StringBuilder();
        int t=Integer.parseInt(br.readLine());
        for(int i=0;i<t;i++) {
        	String p=br.readLine();
        	int n=Integer.parseInt(br.readLine());
        	String x=br.readLine();
        	Deque<String> dq=new ArrayDeque<String>();
        	if (n > 0) {
                String[] arr = x.substring(1, x.length() - 1).split(",");

                for (String a : arr) {
                    dq.addLast(a);
                }
            }

            boolean reverse = false;
            boolean error = false;
            for (int j = 0; j < p.length(); j++) {
                if (p.charAt(j) == 'R') {
                    reverse = !reverse;
                } else {
                    if (dq.isEmpty()) {
                        error = true;
                        break;
                    }

                    if (reverse) {
                        dq.pollLast();
                    } else {
                        dq.pollFirst();
                    }
                }
            }
            if (error) {
                answer.append("error\n");
            } else {
                answer.append("[");

                while (!dq.isEmpty()) {
                    answer.append(reverse ? dq.pollLast() : dq.pollFirst());

                    if (!dq.isEmpty()) {
                        answer.append(",");
                    }
                }

                answer.append("]\n");
            }
        }
        System.out.println(answer);
    }
}
