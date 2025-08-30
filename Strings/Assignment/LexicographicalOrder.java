package Strings.Assignment;

public class LexicographicalOrder {
    public static void main(String [] args){
      String str1 = "ananya";
      String str2 = "unique";
      int ans = str1.compareTo(str2);
        if (ans < 0) {
            System.out.println(str1+"comes before "+str2);
        } 
        else if (ans > 0) {
         System.out.println(str1+"comes after"+str2);
        } 
        else {
            System.out.println(str1+"and"+str2+"are equal");
        }
   }
}
        
    
