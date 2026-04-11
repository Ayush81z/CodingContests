package Biweekly180;

public class pro2 {
    public static void main(String[] args) {
        int[] arr = {1,34,7};
        int num = 2;
        System.out.println(countDigitOccurrences(arr,num));
    }

    public static int countDigitOccurrences(int[] nums, int digit) {
        int count = 0;
        for (int n : nums) {
            int curr = Math.abs(n);
            if (curr == 0 && digit ==0) count++;
            while (curr > 0) {
                int d = curr % 10;
                if (d == digit) count++;
                curr /= 10;
            }
        }
        return count;
    }
}
