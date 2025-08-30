package Recursion.Assignments;
import java.util.Arrays;
public class sumTriangle {
    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        printSumTriangle(arr);
    }
    public static void printSumTriangle(int[] arr) {
        // Base case: if array has only one element, print it and return
        if (arr.length == 1) {
            System.out.println(Arrays.toString(arr));
            return;
        }
        // Print the current array
        System.out.println(Arrays.toString(arr));
        
        // Create new array with sums of consecutive elements
        int[] newArr = new int[arr.length - 1];
        for (int i = 0; i < arr.length - 1; i++) {
            newArr[i] = arr[i] + arr[i + 1];
        }
        
        // Recursively process the new array
        printSumTriangle(newArr);
    }
}
