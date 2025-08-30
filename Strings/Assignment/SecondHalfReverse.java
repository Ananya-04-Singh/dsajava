package Strings.Assignment;

public class SecondHalfReverse {
    public static void main(String [] args){
        String s="Ananya";
        if(s.length()%2!=0) {
            System.out.println("required a even string"); 
            return;
        }else{
            String firstHalf = (s.substring(0,s.length()/2));
            String secondHalf =( s.substring(s.length()/2));

            String u=new StringBuilder (secondHalf).reverse().toString();
            String t=firstHalf +u;
            System.out.println(t);
        }
    }
}
