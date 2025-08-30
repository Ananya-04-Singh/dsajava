package Strings.Lecture;

import java.util.Scanner;

public class LengthAndCharAt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int count = s.length();
        System.out.println(count);
        for (int i = 0; i < count; i++) {
            System.out.println(s.charAt(i));
        }
        sc.close();

    }
}
