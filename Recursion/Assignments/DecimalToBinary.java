package Recursion.Assignments;
import java.util.Scanner;
 
public  class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int decimal = sc.nextInt();

        System.out.print("Binary representation: ");
        convertToBinary(decimal);
        System.out.println();
        sc.close();
    }

    public static void convertToBinary(int n) {
        if (n == 0) return;

        convertToBinary(n / 2);
        System.out.print(n % 2);
    }
}
