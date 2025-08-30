package Recursion.Lecture;
import java.util.Scanner;
public class Factorial {
    static int fact(int n){
        if(n<=1)  return 1;
        int answer=n*fact(n-1);
        return answer;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter number:");
        int n=sc.nextInt();
        int ans=fact(n);
        System.out.println(ans);
        sc.close();
    }
}
