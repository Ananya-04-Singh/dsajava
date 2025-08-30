package Recursion.Lecture;
import java.util.Scanner;
public class fibonacci {
    static int fibo(int n){
        if(n<=1) return n;
        return fibo(n-1) + fibo(n-2);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter position:");
        int a=sc.nextInt();
        int ans = fibo(a);
        System.out.println(ans);
        sc.close();
    }
}
