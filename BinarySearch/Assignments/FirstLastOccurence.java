package BinarySearch.Assignments;
import java.util.Scanner;
public class FirstLastOccurence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 2, 3, 4, 4, 5, 6, 6 };
        int x = sc.nextInt();
        int lo = 0, hi = arr.length - 1, mid = 0, fp = -1, lp = -1;
        while (lo <= hi) {
            mid = lo + (hi - lo) / 2;
            if (arr[mid] == x) {
                fp = mid;
                hi = mid - 1; // Search in the left half
            } else if (arr[mid] < x)
                lo = mid + 1;
            else
                hi = mid - 1;
        }
        lo = 0;
        hi = arr.length - 1;
        while (lo <= hi) {
            mid = lo + (hi - lo) / 2;
            if (arr[mid] == x) {
                lp = mid;
                lo = mid + 1; // Search in the right half
            } else if (arr[mid] < x)
                lo = mid + 1;
            else
                hi = mid - 1;
        }
        System.out.println(fp);
        System.out.println(lp);

        sc.close();
    }
}
