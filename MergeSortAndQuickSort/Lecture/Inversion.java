package MergeSort.Lecture;

public class Inversion {
   static  int count=0;
    public static void main(String[] args) {
        int []arr={9,8,7,2,6,3,5};
        mergeSort(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println(count);

    }
    public static void mergeSort(int [] arr){
        int n = arr.length;
        if(n==1) return; //base case
        //divide 
        int [] a = new int [n/2];
        int [] b = new int [n-n/2];
        //copy paste values
        for(int i=0;i<n/2;i++){
            a[i]=arr[i];
        }
        for(int i=0;i<n-n/2;i++){
            b[i]=arr[i+n/2];
        }
        mergeSort(a); //recursive call for part a
        mergeSort(b); //recursive call for part b
        inversion(a,b);
        merge(a,b,arr); //call for merging a and b
        a=null;b=null;  //free up the memory
    }
    public static void merge(int []a,int []b,int []arr){
        int i=0,j=0,k=0;
        while(i<a.length && j<b.length){
            if(a[i]>b[j]) {
                arr[k]=b[j];
                j++;k++;
            }
            else {
                arr[k]=a[i];
                i++;k++;
            }
        }
        while(j<b.length) arr[k++]=b[j++];
        while(i<a.length) arr[k++]=a[i++];
    }

    public static void inversion(int []a,int []b){
       int i=0,j=0;
       while(i<a.length && j<b.length){
          if(a[i]>b[j]){
             count+=(a.length-i);
             j++;
            }
            else i++;
        }
    }
    
}
