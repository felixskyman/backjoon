import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));	
        int a = Integer.parseInt(br.readLine());
        int room = 1;
        int count = 1;

        while (a > room) {
            room += 6 * count;
            count++;
        }
        System.out.println(count);
    }
}