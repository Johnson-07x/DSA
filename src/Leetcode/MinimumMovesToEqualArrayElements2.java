package Leetcode;

import java.util.Arrays;

//Leetcode no.462
public class MinimumMovesToEqualArrayElements2 {
    public static int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int median = nums[nums.length / 2];

        int sum = 0;
        for (int num : nums) {
            sum += Math.abs(num - median);
        }

        return sum;
    }

    public static void main(String[] args) {
        int[] arr = {1,10,2,9};
        int result = minMoves2(arr);
        System.out.println(result);
    }
}
