package BinarySearch.Assignments;

public class RepeatedNumber {
    public static void main(String[] args){
        int [] arr={1,2,3,3,3,4,4,5};
        int hi=arr.length-1,lo=0,mid=0;
        int repeated=0;
        while(lo<=hi){
            mid=lo+(hi-lo)/2;
            if(arr[mid]==mid+1){
                lo=mid+1;//no repeated elements till now
            }else {
                hi=mid-1;
                repeated=arr[mid];
           }
       }
       System.out.println(repeated);
      
    }
}
