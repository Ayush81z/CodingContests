package Starters233;

import java.util.Scanner;

public class Movie_2 {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt();
            int m = scanner.nextInt();
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();

            //up until the c can give combo
            int comboval = Math.min(n,m);


            int Intcost = comboval * Math.min(c , a+b);

            int leftN = n - comboval;
            int leftM = m - comboval;

            int total = Intcost + leftN * a + leftM * b;
            System.out.println(total);
        }

    }
}
