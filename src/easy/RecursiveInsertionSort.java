package easy;

import java.util.Arrays;

public class RecursiveInsertionSort {

    public static void main(String[] args) {
        int[] arr = {5, 11, 15, 6, 13};
        System.out.println("Before Sorting: " + Arrays.toString(arr));
        insertionSort(arr, arr.length);
        System.out.println("After Sorting: " + Arrays.toString(arr));
    }

    static void insertionSort(int[] arr, int n) {
        if(n <= 1) {
            return;
        }

        insertionSort(arr, n - 1);

        // Insert the last element at its correct position
        int last = arr[n - 1];
        int j = n - 2;

        while(j >= 0 && arr[j] > last) {
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j + 1] = last;

    }

}
