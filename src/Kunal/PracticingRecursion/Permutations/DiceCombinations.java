package Kunal.PracticingRecursion.Permutations;

public class DiceCombinations {
    public static void printCombinations(String p, int target) {
        if (target == 0) {
            System.out.println(p);
            return;
        }

        for (int i = 1; (i <= 6) && (i <= target); i++) {
            printCombinations(p + i, target - i);
        }
    }

    public static void main(String[] args) {
        int target = 4;
        printCombinations("", target);
    }
}
