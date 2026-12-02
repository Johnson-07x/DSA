package Leetcode;

// Leetcode no.3498
public class ReverseDegreeOfString {
    public static int reverseDegree(String s) {
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int index = ('z' - ch) + 1;
            result += index * (i + 1);
        }

        return result;
    }

    public static void main(String[] args) {
        String s = "abc";
        int result = reverseDegree(s);
        System.out.println(result);
    }
}
