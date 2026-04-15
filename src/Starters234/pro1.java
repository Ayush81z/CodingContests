package Starters234;

import java.util.Scanner;

public class pro1 {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int lessprofit = n*100;
        if (n <= 2) {
            System.out.println(lessprofit);
        }
        else {
            int bribeval = n * 60 + k;
            if (bribeval < lessprofit) {
                System.out.println(bribeval);
            }
            else {
                System.out.println(lessprofit);
            }
        }
    }
}
