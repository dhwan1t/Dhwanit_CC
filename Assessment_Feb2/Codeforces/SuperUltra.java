package CC_Assessment_Feb2.Codeforces;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class SuperUltra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            if (n < 5) {
                System.out.println(-1);
                continue;
            }

            ArrayList<Integer> res = new ArrayList<>();
            if (n == 5) {
                res.addAll(Arrays.asList(2, 4, 5, 1, 3));
            }
            else if (n == 6) {
                res.addAll(Arrays.asList(1, 3, 5, 4, 6, 2));
            }
            else if (n == 7) {
                res.addAll(Arrays.asList(1, 3, 5, 7, 2, 6, 4));
            }
            else {
                res.addAll(Arrays.asList(1, 3, 5, 7, 2, 6, 8, 4));
                for (int i = 10; i <= n; i += 2) {
                    res.add(i);
                }
                for (int i = 9; i <= n; i += 2) {
                    res.add(i);
                }
            }
            for (int x : res) {
                System.out.print(x + " ");
            }
            System.out.println();
        }
    }
}


