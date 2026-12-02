package Kunal.PracticingRecursion.Subset_Subsequences;

import java.util.ArrayList;
import java.util.List;

public class SubsetOfWord {
    public static void printSubsets(String processed, String unprocessed) {
        if (unprocessed.isEmpty()) {
            System.out.println(processed);
            return;
        }

        char ch = unprocessed.charAt(0);
        printSubsets(processed + ch, unprocessed.substring(1));
        printSubsets(processed, unprocessed.substring(1));
    }

    public static List<String> collectSubsets(String p, String up) {
        if (up.isEmpty()) {
            List<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);
        List<String> notTake = collectSubsets(p, up.substring(1));
        List<String> take = collectSubsets(p + ch, up.substring(1));

        notTake.addAll(take);
        return notTake;
    }

    public static List<String> collectWithASCII(String p, String up) {
        if (up.isEmpty()) {
            List<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);
        List<String> notTake = collectWithASCII(p, up.substring(1));
        List<String> take = collectWithASCII(p + ch, up.substring(1));
        List<String> ascii = collectWithASCII(p + (ch + 0), up.substring(1));

        notTake.addAll(take);
        notTake.addAll(ascii);
        return notTake;
    }

    public static void main(String[] args) {
        String str = "abc";
        printSubsets("", str);
        List<String> result = collectSubsets("", str);
        List<String> resultWithASCII = collectWithASCII("", str);
        System.out.println(result);
        System.out.println(resultWithASCII);
    }
}
