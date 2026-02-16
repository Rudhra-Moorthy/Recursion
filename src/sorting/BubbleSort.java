package sorting;

import java.util.Arrays;

public class BubbleSort {

    public static void main(String[] args) {
        int[] arr = {3, 6, 8, 4, 7, 2, 1};
        bubble(arr, arr.length - 1, 0);
        System.out.println(Arrays.toString(arr));
    }

    private static void bubble(int[] arr, int n, int i) {

        if(n == 0) {
            return;
        }

        if(i < n) {
            if(arr[i] > arr[i + 1]) {
                swap(arr, i, i + 1);
            }
            bubble(arr, n, i + 1);
        }
        else {
            bubble(arr, n - 1, 0);
        }
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

}
