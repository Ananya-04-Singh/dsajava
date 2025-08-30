package Recursion.Lecture;

import java.util.Scanner;

public class subset {
    public static void subsets(int i, String s, String ans) {
        if (i == s.length()) { // basecase
            System.out.println(ans);
            return;
        }
        subsets(i + 1, s, ans);// not take
        ans += s.charAt(i);
        subsets(i + 1, s, ans);// take

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string :");
        String s = sc.nextLine();
        subsets(0, s, "");
        sc.close();
    }

}
