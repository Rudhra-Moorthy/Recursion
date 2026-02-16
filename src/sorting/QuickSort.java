package sorting;

import java.util.Arrays;

public class QuickSort {

    public static void main(String[] args) {

        int[] arr = {2, 5, 3, 20, 30, 4, 8};
        quickSort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));

    }

    private static void quickSort(int[] arr, int low, int high) {
        if(low >= high) {
            return;
        }

        int start = low, end = high;
        int mid = start + (end - start) / 2;
        int pivot = arr[mid];

        while(start <= end) {

            while(arr[start] < pivot) {
                start++;
            }
            while(arr[end] > pivot) {
                end--;
            }

            if(start <= end) {
                swap(arr, start, end);
                start++;
                end--;
            }

        }

        quickSort(arr, low, end);
        quickSort(arr, start, high);

    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

}
