package Strings.Lecture;
public class HighestString {
    public static void main(String[] args){
       String [] s={"1234","4567","13456","7890"};
       String max=s[0];
       for(int i=1;i<s.length;i++){
       max= Maximum(max,s[i]);}
       System.out.println(max); 
    }
       public static String Maximum(String max,String s){
        String a=Purify(max);  String b=Purify(s);
        if(a.length()>b.length()) return max;
        if(a.length()<b.length()) return s;
        for(int i=0;i<a.length();i++){
            if(a.charAt(i)!=b.charAt(i)){
                if(a.charAt(i)>b.charAt(i)) return max;
                else return s;
            }
        }      if(max.length()>=s.length()) return max;
                 else return s;
    }      
      public static String Purify(String a){
        for(int i=0;i<a.length();i++){
            if(a.charAt(i)!='0') return a.substring(i);
        }     return a;
       }
    }