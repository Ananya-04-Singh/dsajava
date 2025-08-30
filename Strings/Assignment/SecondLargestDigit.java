package Strings.Assignment;
import java.util.Scanner;
public class SecondLargestDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        int max=0;
        int smax=0;
        int digit=0;
        for(int i=0;i<s.length();i++){
            digit = s.charAt(i)-'0';
            if(max<digit){
                max=digit;
            }
        }
        for(int i=0;i<s.length();i++){
            digit = s.charAt(i)-'0';
            if(max>digit && smax<digit){
                smax=digit;
            }
        }System.out.println(max);
        System.out.println(smax);
    }
}
