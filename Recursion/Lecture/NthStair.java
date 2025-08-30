package Recursion.Lecture;
import java.util.Scanner;
public class NthStair {
    static int Stair(int n){
        if(n<=2) return n;//base case
        return Stair(n-1) + Stair(n-2);//recursive call
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter number :");
        int n = sc.nextInt();
        System.out.println(Stair(n)); // call
    }
    
}
