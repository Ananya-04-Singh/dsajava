package Sorting;

public class Selection {
    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void main(String[] args) {
        int[] arr = { 2, 3, 8, 1, 7, 5, 9, 4 };
        int minIndx = -1;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                // comparing elemnts
                if (arr[i] > arr[j]) {
                    minIndx = j;
                    // swap the elements
                    swap(arr, i, minIndx);
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
    }
}
