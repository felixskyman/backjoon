
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for (int tc = 0; tc < t; tc++) {

            int k = Integer.parseInt(br.readLine());

            PriorityQueue<int[]> minHeap =
                new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

            PriorityQueue<int[]> maxHeap =
                new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

            boolean[] deleted = new boolean[k];

            for (int i = 0; i < k; i++) {

                StringTokenizer st = new StringTokenizer(br.readLine());

                String command = st.nextToken();
                int num = Integer.parseInt(st.nextToken());

                if (command.equals("I")) {

                    minHeap.add(new int[]{num, i});
                    maxHeap.add(new int[]{num, i});

                } else {

                    if (num == 1) {

                        for (; !maxHeap.isEmpty()
                                && deleted[maxHeap.peek()[1]];) {
                            maxHeap.poll();
                        }

                        if (!maxHeap.isEmpty()) {
                            int[] cur = maxHeap.poll();
                            deleted[cur[1]] = true;
                        }

                    } else {

                        for (; !minHeap.isEmpty()
                                && deleted[minHeap.peek()[1]];) {
                            minHeap.poll();
                        }

                        if (!minHeap.isEmpty()) {
                            int[] cur = minHeap.poll();
                            deleted[cur[1]] = true;
                        }
                    }
                }
            }

            for (; !minHeap.isEmpty()
                    && deleted[minHeap.peek()[1]];) {
                minHeap.poll();
            }

            for (; !maxHeap.isEmpty()
                    && deleted[maxHeap.peek()[1]];) {
                maxHeap.poll();
            }

            if (minHeap.isEmpty() || maxHeap.isEmpty()) {
                sb.append("EMPTY\n");
            } else {
                sb.append(maxHeap.peek()[0])
                  .append(" ")
                  .append(minHeap.peek()[0])
                  .append("\n");
            }
        }

        System.out.print(sb);
    }
}
