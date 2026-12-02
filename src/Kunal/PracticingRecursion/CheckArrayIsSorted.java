package Kunal.PracticingRecursion;

public class CheckArrayIsSorted {
    public static boolean checkSorted(int[] arr, int idx) {
        if (idx == arr.length - 1) return true;
        if (arr[idx] > arr[idx + 1]) return false;

        return checkSorted(arr, idx + 1);
    }

    public static void main(String[] args) {
        int[] arr = {1,3,6,7,9,14};
        boolean result = checkSorted(arr, 0);
        System.out.println(result);
    }
}
