package BinarySearch.Lecture;
  public class UpperBound {
        public static void main(String[] args) {
            int [] arr={10,20,30,40,77,79};
            int n=arr.length;
            int target=77;
            int lo=0,ub=n,hi=n-1;
            while(lo<=hi){
                int mid = lo +(hi-lo)/2;
                if(arr[mid]>target){
                    ub=Math.min(ub,mid);
                    hi = mid-1;                  
                }
                else lo= mid +1;
            }
            System.out.println(ub);
        }
    }
