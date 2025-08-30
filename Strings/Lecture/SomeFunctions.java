package Strings.Lecture;
public class SomeFunctions {
    public static void main(String[] args) {
        String s="Ananya Singh";
        System.out.println(s.indexOf("a"));
        System.out.println(s.lastIndexOf("a"));
        String x="abcd";
        String y="efgh";
        System.out.println(x.compareTo(y));
        System.out.println(x.contains("a"));
        System.out.println(s.startsWith("anan"));
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());
        System.out.println(x.concat(y));
        System.out.println(x+y);//use of + operator
        System.out.println(s.substring(1,7));
        //printing all substring
        for(int i=0;i<s.length();i++){ 
            System.out.print(s.substring(0,i)+" ");
        }
    }
}
