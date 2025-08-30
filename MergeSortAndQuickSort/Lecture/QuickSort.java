package MergeSortAndQuickSort.Lecture;
public class QuickSort {
    public static void main(String[] args){
        int [] arr = {2,3,4,5,6,7};
        int n = arr.length;
        quickSort(arr,0,n-1); //function call
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]+" ");
        }
    }
    public static void quickSort (int [] arr,int lo,int hi){
        if(lo>=hi) return;
        int idx = partition(arr,lo,hi); //function call 
        quickSort(arr, lo, idx-1); //recursive call for one part
        quickSort(arr, idx+1, hi); //recursive call for another part
    }
    public static int partition(int []arr,int lo,int hi){
        int pivot = arr[lo],pivotIdx = lo;
        int smallcount = 0;
        for (int i = lo+1; i <=hi; i++) {
            if(arr[i]<=pivot)  smallcount++;
        }
        int correctIdx = pivotIdx + smallcount; //correct position of pivot element
        swap(arr,pivotIdx,correctIdx); //swapping
        //partition
        int i=lo,j=hi;
        while(i<correctIdx && j>correctIdx){
            if(arr[i]<=pivot) i++;
            else if(arr[j]>pivot) j--;
            else if(arr[i]>pivot && arr[j]<=pivot)
             swap(arr,i,j);
       }
       return correctIdx;
    }
    public static void swap(int [] arr,int i,int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
