package Strings.Assignment;

public class Palindrome {
    public static void main(String[] args){
        String s="madam";
        String t="";
        for(int i=s.length()-1;i>=0;i--){
            t+=s.charAt(i);
        }
        if(t.equals(s))
        System.out.println("true");
        else  System.out.println("false");
    }
    
}
