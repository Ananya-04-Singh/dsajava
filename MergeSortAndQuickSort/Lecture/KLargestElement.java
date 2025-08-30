package MergeSortAndQuickSort.Lecture;
public class KLargestElement {
    public static void main(String[] args) {
       int [] arr={2,3,4,5,6,7,8};
       int k=4;
       int ans = quickSelect(arr,0,arr.length-1,arr.length-k);
       System.out.println(ans);   
    }
    public static int quickSelect (int [] arr,int lo,int hi,int k){   
        if(lo>hi) return -1;
        int idx = partition(arr,lo,hi); //function call 
        if(idx==k)  { 
            return  arr[idx]; 
        }
        else if(idx>k)  return quickSelect(arr, lo, idx-1,k); //left
        else   return quickSelect(arr, idx+1, hi,k); //right
    }
    public static int partition(int []arr,int lo,int hi){
        int pivot = arr[lo+(hi-lo)/2],pivotIdx = lo+(hi-lo)/2;
        int smallcount = 0;
        for (int i = lo; i <= hi; i++) {
            if (arr[i] < pivot || (arr[i] == pivot && i != pivotIdx)) {
                smallcount++;
            }
        }
        
        int correctIdx = lo + smallcount; //correct position of pivot element
        swap(arr,pivotIdx,correctIdx); //swapping
        //partition
        int i=lo,j=hi;
        while(i<correctIdx && j>correctIdx){
            if(arr[i]<=arr[correctIdx]) i++;
            else if(arr[j]>arr[correctIdx]) j--;
            else if(arr[i]>arr[correctIdx] && arr[j]<=arr[correctIdx])
             {
                swap(arr,i,j);  
                i++;j--;
             }
       }
       return correctIdx;
    }
    public static void swap(int [] arr,int i,int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
