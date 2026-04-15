package Starters234;

import java.util.Arrays;
import java.util.Scanner;

public class pro3 {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner scanner  = new Scanner(System.in);
        int t = scanner.nextInt();
        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt();
            int[] arr = new int[n];
            for (int j = 0; j < n; j++) {
                arr[j] = scanner.nextInt();
            }
            Arrays.sort(arr);

            int sum = 0;
            int count = 0;

            for (int j = n-1; j >= 0; j--) {
                sum += arr[j];
                if (sum >= 0) {
                    count++;
                }
                else {
                    break;
                }
            }
            System.out.println(count);
        }

    }
}
