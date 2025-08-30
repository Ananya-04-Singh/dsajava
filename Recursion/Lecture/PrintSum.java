package Recursion.Lecture;
import java.util.Scanner;
public class PrintSum {
    static void sum(int n,int s){
        if(n==0){  //base case
            System.out.println(s);
            return;
        }
        sum(n-1,s+n); // call and work
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number");
        int n = sc.nextInt();
        sum(n,0);
        sc.close();
    }
}
