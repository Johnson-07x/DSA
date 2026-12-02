package Leetcode;

import java.util.TreeSet;

// Leetcode no.1201
public class UglyNumber3 {
    public static int nthUglyNumber(int n, int a, int b, int c) {
        TreeSet<Long> sequence = new TreeSet<>();
        for (long i = 1; i <= n; i++) {
            sequence.add(i * a);
            sequence.add(i * b);
            sequence.add(i * c);
        }

        int count = 0;
        for (long num : sequence) {
            if (num % a == 0 || num % b == 0 || num % c == 0) count++;
            if (count == n) return (int) num;
        }

        return 0;
    }

    public static void main(String[] args) {
        int n = 4;
        int a = 2;
        int b = 3;
        int c = 4;
        int result = nthUglyNumber(n, a, b, c);
        System.out.println(result);
    }
}
