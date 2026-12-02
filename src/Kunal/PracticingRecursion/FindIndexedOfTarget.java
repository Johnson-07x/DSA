package Kunal.PracticingRecursion;

import java.util.ArrayList;

public class FindIndexedOfTarget {
    public static ArrayList<Integer> findIndexes(int[] arr, int target, int idx) {
        ArrayList<Integer> result = new ArrayList<>();

        if (idx == arr.length) return result;
        if (arr[idx] == target) result.add(idx);

        ArrayList<Integer> ansFromBelow = findIndexes(arr, target, idx + 1);

        result.addAll(ansFromBelow);

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1,3,2,4,5,4,6,7};
        int target = 4;
        ArrayList<Integer> result = findIndexes(arr, target, 0);
        System.out.println(result);
    }
}
