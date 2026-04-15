package Starters234;

import java.util.Scanner;

public class pro2 {
    public static void main (String[] args) throws java.lang.Exception{
        Scanner scanner  = new Scanner(System.in);
        int t = scanner.nextInt();
        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt();
            int m = scanner.nextInt();
            int total = 0;
            while (n!=m) {
                total += n;
                n--;
            }
            System.out.println(total);
        }
    }
}
