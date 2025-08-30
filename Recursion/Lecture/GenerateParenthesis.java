package Recursion.Lecture;

import java.util.Scanner;

public class GenerateParenthesis {
    public static void Print(int open,int close,int n,String s ) {
        if(s.length()==2*n) {     //basecase
            System.out.println(s);
            return;
        }
        if(open<n) Print(open+1,close,n,s+"(");  //recursive call
        if(close<open) Print(open,close+1,n,s+")"); //recursive call
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number:");
        int n = sc.nextInt();
        Print(0,0,n,"");   //method call
        sc.close();
    }
}
