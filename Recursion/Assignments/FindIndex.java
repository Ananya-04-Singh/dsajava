package Recursion.Assignments;

import java.util.Scanner;

public class FindIndex {
    public static int find(int[] arr, int a, int i) {
        if (i == arr.length) {
            System.out.println("not found");
            return -1;
        }
        if (a == arr[i]) { // work
            return i;
        }
        return find(arr, a, i + 1); // recursive call
    }

    public static void main(String[] args) {
        int[] arr = { 2, 3, 4, 5, 6, 7 };
        Scanner sc = new Scanner(System.in);
        System.out.println("enter  element :");
        int a = sc.nextInt();
        int ans = find(arr, a, 0);// function call
        System.out.println(ans);
        sc.close();
    }
}
