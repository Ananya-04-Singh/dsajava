package Recursion.Assignments;

import java.util.Scanner;

public class SumOFOdd {
    public static int sumOfOdd(int a, int b, int sum) {
        if (a > b) // basecase
            return sum;
        if (a % 2 != 0) // work
            sum += a;
        return sumOfOdd(a + 1, b, sum); // recursive call
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first number :");
        int a = sc.nextInt();
        System.out.println("enter second number:");
        int b = sc.nextInt();
        int ans = sumOfOdd(a, b, 0); // function call
        System.out.println(ans);
        sc.close();
    }
}
