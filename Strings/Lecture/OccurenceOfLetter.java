package Strings.Lecture;
public class OccurenceOfLetter {
  public static void main(String[] args){
     String s="laaalallalala";
     int [] freq = new int[26];
     int idx=0;
     for(int i=0;i<s.length();i++){
         char ch=s.charAt(i);
         idx=(int)ch-97;
         freq[idx]++;
        }//finding maximum frequency
     int maxi=0,maxIndex=0;
     for(int i=0;i<26;i++){
         maxi= Math.max(maxi,freq[i]);
         if (maxi == freq[i]) {
              maxIndex = i; // Update the index when we find a new max frequency
           }
        } 
        System.out.println(maxi);
        System.out.println((char)(maxIndex+'a'));
   }
}
