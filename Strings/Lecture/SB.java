package Strings.Lecture;
import java.util.Scanner;
public class SB {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String t=sc.nextLine();
        StringBuilder sb= new StringBuilder(sc.nextLine());
        StringBuilder u= new StringBuilder(t);
        StringBuilder a= new StringBuilder("");
      System.out.println(a.length());
        System.out.println(u);
        System.out.println(sb);

        sc.close();

    }}

