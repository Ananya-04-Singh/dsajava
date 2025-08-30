package Strings.Lecture;

public class Toggle {
    public static void main(String[] args) {
        String s="Ananya";
        StringBuilder sb=new StringBuilder(s);
        for(int i=0;i<sb.length();i++){
           char ch=sb.charAt(i) ;
           if(ch>=65&&ch<=90) {//capital
            ch+=32;
           sb.setCharAt(i,ch);
           }
           else if(ch>=97&&ch<=122){ //small
            ch-=32;
            sb.setCharAt(i,ch);
            } 
        }
        System.out.println(sb);
    }
}
