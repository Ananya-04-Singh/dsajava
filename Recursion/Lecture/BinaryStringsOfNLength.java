package Recursion.Lecture;

import java.util.Scanner;

public class BinaryStringsOfNLength {
    public static void BinaryString(int a, String s) {
        int m = s.length();
        if (m == a) {
            System.out.println(s);
            return;
        }
        if (m == 0 || s.charAt(m - 1) == '0') {
            BinaryString(a, s + 0);
            BinaryString(a, s + 1);
        } else
            BinaryString(a, s + 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number:");
        int a = sc.nextInt();
        BinaryString(a, "");
        sc.close();
    }
}
