package Sorting.Assignment;
public class SortingString {
    public static void main(String[] args) {
        String str ="edcba"; 
        char [] arr = str.toCharArray();    
        for(int i=1;i<arr.length;i++){
            char key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                 arr[j + 1] = arr[j];
                  j--;
                }    
         arr[j + 1] = key;
        }
        for(int i=0;i<arr.length;i++){
         System.out.print(arr[i]+" ");
        }
    }
}
