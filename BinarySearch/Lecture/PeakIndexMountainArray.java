package BinarySearch.Lecture;
public class PeakIndexMountainArray {
    public static void main(String[] args) {
        int [] arr={23,34,56,78,65,54,43};
        int lo=0,hi=arr.length-1,mid=0,peakIndex=0;
        while(lo<hi){
            mid=(lo+hi)/2;
            if(arr[mid]>arr[mid+1] && arr[mid]>arr[mid-1]){
                peakIndex =mid;
                break;
            }else if(arr[mid]>arr[mid+1] && arr[mid]<arr[mid-1]){
                hi=mid-1;
            }else   if(arr[mid]<arr[mid+1] && arr[mid]>arr[mid-1]){
                lo=mid+1;
            }
        }
        System.out.println(peakIndex);
    }
}
