package Strings.Assignment;
import java.util.Scanner;
public class StringToInt {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        int a=0;
        if(s.length()>10) {
            System.out.println("string must have atmost 10 letters");
        }else{
             for(int i=0;i<s.length();i++){
                 a=a*10+(s.charAt(i)-'0');
               }
             System.out.println(a);
            }
        sc.close();   
    }
}
