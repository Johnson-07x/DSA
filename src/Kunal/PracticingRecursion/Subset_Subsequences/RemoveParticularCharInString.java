package Kunal.PracticingRecursion.Subset_Subsequences;

public class RemoveParticularCharInString {
    public static String removeChar(String processed, String unprocessed, char ch) {
        if (unprocessed.isEmpty()) return processed;
        char first = unprocessed.charAt(0);
        if (first == ch) {
            return removeChar(processed, unprocessed.substring(1), ch);
        }
        return removeChar(processed + first, unprocessed.substring(1), ch);
    }

    public static void main(String[] args) {
        String str = "baccad";
        String result = removeChar("", str , 'a');
        System.out.println(result);
    }
}
