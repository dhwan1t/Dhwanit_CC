package CC_Assessment_Feb2.CSES;

import java.io.*;

public class CSES_Submission2 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine().trim());

        while (n-- > 0) {
            int x = Integer.parseInt(br.readLine().trim());
            int count = 0;

            for (int j = 1; j * j <= x; j++) {
                if (x % j == 0) {
                    if (j * j == x) count++;
                    else count += 2;
                }
            }
            sb.append(count).append('\n');
        }

        System.out.print(sb.toString());
    }
}