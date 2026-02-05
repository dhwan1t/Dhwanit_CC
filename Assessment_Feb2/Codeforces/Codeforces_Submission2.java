package CC_Assessment_Feb2.Codeforces;

import java.util.ArrayList;
import java.util.Scanner;

public class Codeforces_Submission2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            if (n <= 5) {
                System.out.println(-1);
                continue;
            }
            ArrayList<Integer> res = new ArrayList<>();

            for (int i = 1; i <= n; i += 2) {
                res.add(i);
            }
            for (int i = 2; i <= n; i += 2) {
                res.add(i);
            }

            for (int x : res) {
                System.out.print(x + " ");
            }
        }
    }
}