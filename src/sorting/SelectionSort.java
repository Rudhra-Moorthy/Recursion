package sorting;

import java.util.Arrays;

public class SelectionSort {

    public static void main(String[] args) {
        int[] arr = {3, 9, 5, 7, 1, 2, 8, 4, 10};
        selection(arr, arr.length, 0, 0);
        System.out.println(Arrays.toString(arr));
    }

    private static void selection(int[] arr, int n, int i, int max) {

        if(n == 1) {
            return;
        }

        if(i < n) {
            if(arr[i] > arr[max]) {
                selection(arr, n, i + 1, i);
            }
            else {
                selection(arr, n, i + 1, max);
            }
        }
        else {
            swap(arr, n - 1, max);
            selection(arr, n - 1, 0, 0);
        }

    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

}
