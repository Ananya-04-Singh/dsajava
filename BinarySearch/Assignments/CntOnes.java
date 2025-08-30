package BinarySearch.Assignments;
public class CntOnes {
    public static void main(String[] args) {
        int[] arr = { 0, 0, 0, 1, 1,1 };
        int lo = 0, hi = arr.length - 1, mid = 0, cnt = 0;
        while (lo <= hi) {
            mid = lo + (hi - lo) / 2;
            if (arr[mid] == 1){
                cnt++;  lo = mid + 1;}
            else if (arr[mid] < 1)
                lo = mid + 1;
            else
                hi = mid - 1;
        }
        System.out.println(cnt);
    }
}
