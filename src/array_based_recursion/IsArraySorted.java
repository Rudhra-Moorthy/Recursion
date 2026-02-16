package array_based_recursion;

import java.util.Arrays;

public class IsArraySorted {

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60}; // true
        int[] arr1 = {10, 30, 20, 40, 60, 50}; // false
        System.out.println("The Array " + Arrays.toString(arr) + ", is sorted: "  + isSorted(arr));
        System.out.println("The Array " + Arrays.toString(arr1) + ", is sorted: "  + isSorted(arr1));
    }

    private static boolean isSorted(int[] arr) {
        return isSortedHelper(arr, 0);
    }

    private static boolean isSortedHelper(int[] arr, int n) {

        if(n == arr.length - 1) {
            return true;
        }

        return arr[n] <= arr[n + 1] && isSortedHelper(arr, n + 1);

    }
}
