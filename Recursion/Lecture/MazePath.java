package Recursion.Lecture;
import java.util.Scanner;
public class MazePath {
    public static int maze(int m,int n){
        if(m==1 || n==1)  return 1;
        int rightWays = maze(m,n-1);
        int downWays = maze(m-1,n);
        return rightWays + downWays;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter n");
        int n = sc.nextInt();
        System.out.println("enter m");
        int m = sc.nextInt();
        int ans = maze(m,n);
        System.out.println(ans);
        sc.close();
    }
}
