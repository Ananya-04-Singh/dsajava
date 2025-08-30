package Strings.Lecture;

public class Append {
    public static void main(String[] args) {
       String s="welcome ";
        StringBuilder sb=new StringBuilder(s);
        sb.append("to me");
        sb.append('*');
        sb.append(65);
       // sb.insertCharAt(9,'h');
        sb.setCharAt(15,'h');
        System.out.println(sb);
    }
}
