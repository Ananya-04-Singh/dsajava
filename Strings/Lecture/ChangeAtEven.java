package Strings.Lecture;
public class ChangeAtEven {
    public static void main(String[] args) {
        String s="Hello World";
        String v="";
        for(int i=0;i<s.length();i++){
            if(i%2==0) v+='a';
            else v+=s.charAt(i);
        }
        System.out.println(v);

    }
}
