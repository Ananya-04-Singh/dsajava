package Recursion.Lecture;

public class Permutations {
    public static void printPermutation(String s, String ans) {
        if (s.length() == 0) { // base case
            System.out.println(ans);
            return;
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            String left = s.substring(0, i);
            String right = s.substring(i + 1);
            printPermutation(left + right, ans + ch);
        }
    }

    public static void main(String[] args) {
        String s = "abcd";
        printPermutation(s, "");
    }
}
