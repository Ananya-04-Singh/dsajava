package Stack.lecture;
import java.util.Stack;
public class StockSpan {
    
    public static void main(String[] args) {
         int [] arr = {100,80,60,70,60,75,85};
        int [] res = new int[arr.length]; //resultant array
        //stack for operation
        Stack<Integer> st = new Stack<>();

        for(int i= 0; i < arr.length ; i++){
          res[i] = 1;
          if(st.isEmpty())  st.push(arr[i]);
          else {
                while(arr[i] >= st.peek()) {
                   st.pop();
                }
              res[i] = st.peek();
            }
            st.push(arr[i]);
        }
        
        for(int i=1 ; i<res.length ; i++){
            int j = 0;
            while(j <= i){
                if(arr[j] == res[i]) {
                  res[i] = i-j;
                  break;
                }
             j++;
            }
        }
       // System.out.println("\nthrough stack");
        for(int p=0 ; p < res.length ; p++){
           System.out.print(res[p]+" ");
        }
    
    }
}
