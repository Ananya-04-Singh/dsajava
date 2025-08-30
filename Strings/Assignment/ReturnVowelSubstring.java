package Strings.Assignment;

public class ReturnVowelSubstring {
  public static void main(String[] args){
     String str="asdfghiop";
     for(int i=0;i<str.length();i++){
         if (isVowel(str.charAt(i))){
             String sub=" ";
             for (int j=i;j<str.length();j++) {
                 if (isVowel(str.charAt(j))) {
                     sub+=str.charAt(j);
                     System.out.println(sub);
                    } else {
                      break;
                    }
               }
            }
        }
    }
    static boolean isVowel(char ch) {
      return "aeiouAEIOU".indexOf(ch) != -1;
    }
}
    
        
                     