package Stack.lecture;
import java.util.*;
public class Brackets {
    public static Boolean isBalanced(String str){

        Stack <Character> st = new Stack<>();

        for(int i=0;i<str.length();i++){
            char n = str.charAt(i);
            if(n == '(') st.push(n);
            else{
                if(st.isEmpty()) return false;
                else if(st.peek() == '(') st.pop();
            }
        }
        if (!st.isEmpty()) return false;
        return true;
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("input the string..");
        String st = sc.nextLine();
        System.out.println(st);
       System.out.println(isBalanced(st));
       sc.close();

    }
}
