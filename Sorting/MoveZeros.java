package Sorting;

public class MoveZeros {
    public static void main(String[] args){
        int [] arr = {2,5,0,6,7,0,3,2,0,8,0}; 
        int cnt=0;
        for(int ele : arr){
            if(ele==0) cnt++;
        }   
        for(int j=0;j<cnt;j++){  
             for(int i=0 ;i<(arr.length-1)-j;i++){
                if(arr[i]==0){
                 int temp = arr[i];
                 arr[i]=arr[i+1];
                 arr[i+1]=temp;
                }
            }
        }
       for(int i=0;i<arr.length;i++){
         System.out.print(arr[i]);
       }

    }
}
