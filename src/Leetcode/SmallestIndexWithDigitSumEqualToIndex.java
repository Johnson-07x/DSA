package Leetcode;

// Leetcode no.3550
public class SmallestIndexWithDigitSumEqualToIndex {
    public static int smallestIndex(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int sum = 0;
            while (num != 0) {
                sum = sum + num % 10;
                num /= 10;
            }
            if (sum == i) return i;
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1,10,11};
        int result = smallestIndex(arr);
        System.out.println(result);
    }
}
