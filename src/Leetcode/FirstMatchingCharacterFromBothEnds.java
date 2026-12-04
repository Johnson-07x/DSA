package Leetcode;

// Leetcode no.3884
public class FirstMatchingCharacterFromBothEnds {
    public static int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) return i;
        }

        return -1;
    }

    public static void main(String[] args) {
        String str = "abcbks";
        int result = firstMatchingIndex(str);
        System.out.println(result);
    }
}
