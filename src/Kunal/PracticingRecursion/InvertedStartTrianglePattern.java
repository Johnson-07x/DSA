package Kunal.PracticingRecursion;

public class InvertedStartTrianglePattern {
    public static void printStar(int r, int c) {
        if (r == 0) return;

        if (c < r) {
            System.out.print("*");
            printStar(r, c + 1);
        } else {
            System.out.println();
            printStar(r - 1, 0);
        }
    }

    public static void main(String[] args) {
        int n = 5;
        // Triangle with 4 stars
        printStar(4, 0);
    }
}
