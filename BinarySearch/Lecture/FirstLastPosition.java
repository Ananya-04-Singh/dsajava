package BinarySearch.Lecture;
public class FirstLastPosition {
  public static void main(String[] args) {
     int [] arr={10,10,10,20,20,30,30,30,40,50,50};
     int n=arr.length;
     int [] ans= new int[2];
     int target=30;
     int lo=0,hi=n-1,fp=-1;
     while(lo<=hi){
         int mid = lo +(hi-lo)/2;
         if(arr[mid]==target){
             if(mid>0 && arr[mid]==arr[mid-1])   hi = mid-1;
              else{ 
                 fp = mid;  
                 break;
               }
            }
            else if(arr[mid]<target) lo= mid +1;
            else if(arr[mid]>target) hi= mid -1;
        }
      int lp=-1;lo=0;hi=n-1;
       while(lo<=hi){
           int mid = lo +(hi-lo)/2;
            if(arr[mid]==target){
               if(mid+1<n && arr[mid]==arr[mid+1])  lo = mid+1;
                else { 
                   lp = mid;  
                   break;
                }
            }
            else if(arr[mid]<target) lo= mid +1;
            else if(arr[mid]>target) hi= mid -1;
        }
      ans[0]=fp;
      ans[1]=lp;
       for(int i=0;i<ans.length;i++){
          System.out.println(ans[i]);
        }
    }
}
