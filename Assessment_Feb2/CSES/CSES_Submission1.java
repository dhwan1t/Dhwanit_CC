package CC_Assessment_Feb2.CSES;

import java.util.Scanner;

public class CSES_Submission1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i=0; i<n; i++){
            int count = 0;
            int x = sc.nextInt();

            for (int j=1; j*j<=x; j++) {
                if (x%j == 0) {
                    if (j*j == x) {
                        count++;
                    } else {
                        count += 2;
                    }
                }
            }
            System.out.println(count);
        }
    }
}