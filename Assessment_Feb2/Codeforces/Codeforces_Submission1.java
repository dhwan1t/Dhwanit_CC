package CC_Assessment_Feb2.Codeforces;

import java.util.ArrayList;
import java.util.Scanner;

public class Codeforces_Submission1 {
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
                res.add(2);
                res.add(4);
                res.add(5);
                res.add(1);
                res.add(3);
            } else {
                int[] arr = {1, 3, 5, 4, 6, 2};
                for (int x : arr) {
                    res.add(x);
                }
            }

            for (int i = 8; i <= n; i += 2) {
                res.add(i);
            }
            for (int i = 7; i <= n; i += 2) {
                res.add(i);
            }
            for (int x : res) {
                System.out.print(x + " ");
            }
            System.out.println();
        }
    }
}