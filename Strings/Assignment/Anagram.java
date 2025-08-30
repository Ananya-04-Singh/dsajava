package Strings.Assignment;
import java.util.Arrays;
import java.util.Scanner;
public class Anagram {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        String str1=sc.nextLine();
        String str2=sc.nextLine();
         System.out.println(isAnagram(str1, str2));  // true
    }
    public static boolean isAnagram(String str1, String str2) {
          if (str1.length() != str2.length()) {
             return false;
            }
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();      
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();     
        Arrays.sort(arr1);
        Arrays.sort(arr2);        
        return Arrays.equals(arr1, arr2);
    }
}

        

    

