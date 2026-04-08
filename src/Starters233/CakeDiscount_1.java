package Starters233;

import java.util.Scanner;

public class CakeDiscount_1 {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println(finalprice(n));
    }

    public static int finalprice(int n) {
        int price = 0;
        for (int i = 0; i < n; i++) {
            price += 100;
        }

        if (n >= 5) {

            int discount = price * 15/100;
            price = price - discount;
        }
        else {
            return price;
        }
        return price;
    }
}
