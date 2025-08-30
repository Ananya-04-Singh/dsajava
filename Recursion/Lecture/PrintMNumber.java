package Recursion.Lecture;
import java.util.Scanner;
public class PrintMNumber {
    //Global variable
    static int n;
    static void Printing(int x){
        if(x>n) return ;//base case
        System.out.println(x);//work
        Printing(x+1);//recursive call
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number:");
        n=sc.nextInt();
        Printing(1);
        sc.close();
    }

}
