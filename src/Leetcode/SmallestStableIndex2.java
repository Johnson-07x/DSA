package Leetcode;

// Leetcode no.3904
public class SmallestStableIndex2 {
    public static int firstStableIndex(int[] nums, int k) {
        int n = nums.length;
        int[] min = new int[n];
        min[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            min[i] = Math.min(min[i + 1], nums[i]);
        }

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            max = Math.max(max, nums[i]);

            int instabilityIndex = max - min[i];

            if (instabilityIndex <= k) return i;
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {5,0,1,4};
        int k = 3;
        int result = firstStableIndex(arr, k);
        System.out.println(result);
    }
}
