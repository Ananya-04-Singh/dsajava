package HashMaps.Lecture;

import java.util.HashSet;

public class CountDistinctInteger {

    static int reverse(int a){
      int x = 0;
       while(a>0){
         x = (x*10)+a%10;
         a=a/10;
       }
       return x;
    }
    public static void main(String[] args) {
        int [] arr = {10,23,45,67,89};
        HashSet <Integer> hs = new HashSet<>();
        for(int i=0 ; i<arr.length ; i++){
          hs.add(arr[i]);
          hs.add(reverse(arr[i]));
        }
        System.out.println(hs.size());

    }
    
}
