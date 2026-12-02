package Leetcode;

// Leetcode no.3871
public class CountCommasInRange2 {
    public static long countCommas(long n) {
        long result = 0;
        long x = 1000;

        while (x <= n) {
            result += n - x + 1;
            x *= 1000;
        }

        return result;
    }

    public static void main(String[] args) {
        long x = 1002;
        long result = countCommas(x);
        System.out.println(result);
    }
}
