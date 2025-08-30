package Recursion.Assignments;
import java.util.Scanner;
public class Stair {
    public static int countWays(int n) {
       //basecases
        if (n == 1)
            return 1;
        if (n == 2)
            return 2;
        if (n == 3)
            return 4;
            //recursivecall
        return countWays(n - 1) + countWays(n - 2) + countWays(n - 3);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        System.out.println(" " + countWays(n)); // Output: 7
        sc.close();
    }
}