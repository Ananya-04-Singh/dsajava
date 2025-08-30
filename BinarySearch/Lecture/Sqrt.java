package BinarySearch.Lecture;
import java.util.Scanner;
public class Sqrt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {2, 3, 4, 5, 6, 7, 8};
        int x = sc.nextInt(); 
        int lo = 0, hi = arr.length - 1, mid, sqrt = -1;
        while (lo <= hi) {
            mid = lo + (hi - lo) / 2;
            long square = (long) arr[mid] * arr[mid]; 
            if (square == x) {
                sqrt = arr[mid];
                break;
            } else if (square < x) {
                sqrt = arr[mid];
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        System.out.println(sqrt);
        sc.close();
    }
}
