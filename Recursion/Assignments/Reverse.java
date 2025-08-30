package Recursion.Assignments;
import java.util.Scanner;
public class Reverse {
    public static int rev(int n,int ans,int r){
        if(n==0) return ans;
        r=n%10;
        n=n/10;
        ans=ans*10+r;
        return rev(n,ans,r);
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(rev(n,0,0));
        sc.close();
    }
}
