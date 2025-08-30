package Stack.lecture;

import java.util.Stack;

public class Prefix_To_Postfix {
    public static void main(String[] args) {
        String s = "-9/*+5346";
        Stack <String> val = new Stack <>();
                
        for(int i = s.length() - 1 ; i>=0 ; i--){
        
         char ch = s.charAt(i);
         int ascii = (int) ch;

         if(ascii >= 48 && ascii <= 57 ) {
                String t = "" + ch;
                val.push(t);
            }
         else{
                String v1 = val.pop();
                String v2 = val.pop();
                
                String t = v1 + v2 + ch ;
                val.push(t);
            }
        }
        System.out.println(val.peek());
                   
    }
}
