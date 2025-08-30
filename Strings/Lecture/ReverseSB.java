package Strings.Lecture;
public class ReverseSB{
    public static void main(String[] args){
        String s="kya ho rhaa hai";
        StringBuilder sb=new StringBuilder(s);
        reverse(sb,sb.length());
        System.out.println(sb);
    }
 static void reverse(StringBuilder sb,int n){
     int j=0;
     for(int i=0;i<n;i++){
        if (sb.charAt(i) == ' ' || i == n-1) {
            int s = (i == n - 1) ? i : i - 1; // Handle the last character
            while (j < s) {
                char temp = sb.charAt(j);
                sb.setCharAt(j, sb.charAt(s));
                sb.setCharAt(s, temp);
                j++;
                s--;
            }
            j = i + 1;
        }
            }
            
  }
}