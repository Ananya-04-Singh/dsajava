package MergeSortAndQuickSort.Assignments;

public class FindSwappedElements {
    public static void main(String[] args) {
        int []arr ={2,3,8,5,6,4,9};
        findAndSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
    public static void findAndSort(int [] arr){
        int i=0;
        while(i<arr.length-1){
            if(arr[i]>arr[i+1]){
                for(int j=i+1;j<arr.length-1;j++){
                    if(arr[j]>arr[j+1]){
                        int temp=arr[i];
                        arr[i]=arr[j+1];
                        arr[j+1]=temp;
                    }
                }
            }
            i++;
        }
    }
}
