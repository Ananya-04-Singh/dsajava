package Sorting.Assignment;
public class BubbleSortDecreasing {
     public static void swap(int []arr,int j,int i){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j]= temp;
     }
    public static void main (String [] args){
        int [] arr={2,3,4,5,6,7};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1;j++){
                if(arr[j+1]>arr[j]) 
                swap(arr,j+1,j);
            }
        }
        for(int j=0;j<arr.length;j++){
            System.out.print(arr[j]);
       }
    }
}

