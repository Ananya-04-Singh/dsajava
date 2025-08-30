package Recursion.Assignments;
import java.util.Scanner;
public class checkingPower {
    public static boolean Checking(int a,int n){
        //boolean flag=false;
        if(n>a ) return false;
        if(n==a) {
            //flag=true;
            return true;
        }
        return Checking(a,n*2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter  number :");
        int a = sc.nextInt();
        boolean flag = Checking(a,1);
        System.out.println(flag);
        sc.close();
    }
}
