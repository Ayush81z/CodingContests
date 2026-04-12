package Biweekly180;

public class pro3 {

    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        System.out.println(minOperations(nums)); // Output: 3
    }

    public static int minOperations(int[] nums) {
        int ops1 = 0;

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];

            //even → prime, odd → non-prime
            if (i % 2 == 0) {
                ops1 += nextPrime(num) - num;
            } else {
                ops1 += nextNonPrime(num) - num;
            }
        }

        return ops1;
    }

    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if ((n & 1) == 0) return false;

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static int nextPrime(int n) {
        if (n <= 2) return 2;
        if ((n & 1) == 0) n++;

        while (!isPrime(n)) {
            n += 2;
        }
        return n;
    }

    public static int nextNonPrime(int n) {
        if (n <= 1) return 1;

        while (isPrime(n)) {
            n++;
        }
        return n;
    }
}