package Recursion.Lecture;

import java.util.Scanner;

public class HCF {
    public static int HCFs(int a, int b) {
        if (a % b == 0)
            return a;
        return HCFs(a % b, a);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number:");
        int a = sc.nextInt();
        System.out.println("enter number:");
        int b = sc.nextInt();
        int ans = HCFs(a, b);
        System.out.println(ans);
    }
}