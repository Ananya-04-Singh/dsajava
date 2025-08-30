package Stack.lecture;

import java.util.Stack;

public class NextGreatestElement {
    public static void main(String[] args) {
        int [] arr = {1,5,3,2,1,6,3,4};
        int [] res = new int[arr.length]; //resultant array

        //through array
        for(int i=0 ; i<arr.length; i++){
            res [i] = -1;
            for(int j = i+1 ; j < arr.length ; j++){
                if(arr[i] < arr[j]) res[i] = arr[j];
                break;
            }
        }

        for(int i=0 ; i<arr.length ; i++){
          System.out.print(arr[i]+" ");
        }
        System.out.println("\n through array");
        for(int i=0 ; i<res.length ; i++){
           System.out.print(res[i]+" ");
        }

        // through stack
        Stack<Integer> st = new Stack<>();
        for(int i= arr.length - 1 ; i >= 0 ; i--){
            res[i] = -1;
            if(st.isEmpty()) st.push(arr[i]);
            else if(arr[i] < st.peek()) {
                res[i] = st.peek();
            }
                st.push(arr[i]);
        }
        
        System.out.println("\nthrough stack");
        for(int i=0 ; i<res.length ; i++){
           System.out.print(res[i]+" ");
        }
    }
    
}
