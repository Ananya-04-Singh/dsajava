package Stack.lecture;
import java.util.*;
public class REmoveConsequences {

    public static int [] remove(int [] arr){
        Stack<Integer> st = new Stack<>();

        for(int i = 0 ; i < arr.length ; i++){
            if(st.isEmpty() || st.peek() != arr[i])  st.push(arr[i]);
           else if(arr[i] ==st.peek()){
                if(i == arr.length-1 || st.peek() != arr[i+1]) st.pop();
            }
        }
         
      int [] res = new int [st.size()];
      for(int i = res.length-1 ; i >= 0 ; i--){
          res[i] = st.pop();
        } 

     return res;
    }
    public static void main(String[] args) {

        int [] arr = {1,2,2,3,4,5,5,5,6,6,7,8,9,9};
        int [] res = remove (arr); //function call
        for(int i=0 ; i<res.length ; i++){
          System.out.print(res[i]+" ");
        }
    }
}
