package Recursion.Lecture;
import java.util.Scanner;
public class Power {
    static int pow(int a,int b){
        if(b==0) return 1;
        int res = a*pow(a,b-1);
        return res;
    }
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter Number");
       int a = sc.nextInt();
       System.out.println("Enter Power");
       int b = sc.nextInt();
       int ans = pow(a,b);
       System.out.println(ans);
       sc.close();
    }
}
