package Recursion.Lecture;
import java.util.Scanner;
public class skippingA {
    public static String Skipping(String s,int i,String ans) {
        if(i==s.length()) return ans; // basecase
        //add char if not a
        if(s.charAt(i)!='a') ans+=s.charAt(i);
        return Skipping(s,i+1,ans); //recursive call and return result
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter string :");
        String s=sc.nextLine();
        String ans = Skipping(s,0,"");//function call
        System.out.println(ans);
        sc.close();
    }
}
