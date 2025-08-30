package BinarySearch.Assignments;
public class RowHaveMoreOnes {
    public static void main(String[] args) {
        int[][] arr = { {0, 1, 1, 1}, {0, 0, 1, 1},{0, 0, 0, 1}};
        int[] r = new int[arr[0].length];
        for (int i = 0; i < arr.length; i++) {
            int lo = 0, hi = arr[0].length - 1;
            int firstOne = arr[0].length; 
                     while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;
                if (arr[i][mid] == 1) {
                    firstOne = mid;
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            }
            r[i] = arr[0].length - firstOne;
        }
        for (int i = 0; i < r.length; i++) {
            System.out.println("Row " + i + " has " + r[i] + " ones.");
        }
    }
}
