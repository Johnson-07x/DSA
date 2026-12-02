package Kunal.PracticingRecursion.Subset_Subsequences;

public class RemoveWord {
    public static String skipWord(String processed, String unprocessed, String skip) {
        if (unprocessed.isEmpty()) return processed;

        char ch = unprocessed.charAt(0);
        if (unprocessed.startsWith(skip)) {
            return skipWord(processed, unprocessed.substring(5), skip);
        }
        return skipWord(processed + ch, unprocessed.substring(1), skip);
    }

    public static void main(String[] args) {
        String str = "dajadfgnappleafo";
        String skip = "apple";
        String result = skipWord("", str, skip);
        System.out.println(result);
    }
}
