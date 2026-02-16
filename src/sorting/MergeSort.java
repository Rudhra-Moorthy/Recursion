package sorting;

import java.util.Arrays;

public class MergeSort {

    public static void main(String[] args) {

        int[] arr = {2, 5, 1, 7, 54, 9, 34, 12};
        mergeSortInPlace(arr,0, arr.length);
        System.out.println(Arrays.toString(arr));
    }

    private static void mergeSort(int[] arr, int length) {

        if(length < 2) {
            return;
        }

        int mid = length / 2;
        int[] leftArr = new int[mid];
        int[] rightArr = new int[length - mid];

        // fill up the leftArr
        for(int i = 0; i < mid; i++) {
            leftArr[i] = arr[i];
        }

        // fill up the rightArr
        for(int i = mid; i < length ;i++) {
            rightArr[i - mid] = arr[i];
        }

        mergeSort(leftArr,mid);
        mergeSort(rightArr, length - mid);

        mergeSort(arr, leftArr, rightArr, mid, length - mid);

    }

    private static void mergeSort(int[] arr, int[] leftArr, int[] rightArr, int left, int right) {

        int i = 0, j = 0, k = 0;

        while(i < left && j < right) {
            if(leftArr[i] <= rightArr[j]) {
                arr[k++] = leftArr[i++];
            }
            else {
                arr[k++] = rightArr[j++];
            }
        }

        while(i < left) {
            arr[k++] = leftArr[i++];
        }
        while(j < right) {
            arr[k++] = rightArr[j++];
        }

    }

    static void mergeSortInPlace(int[] arr, int start, int end) {
        if(end - start == 1) {
            return;
        }

        int mid = (end + start) / 2;
        mergeSortInPlace(arr, start, mid);
        mergeSortInPlace(arr, mid, end);

        mergeSortInPlace(arr, start, mid, end);
    }

    static void mergeSortInPlace(int[] arr, int start, int mid, int end) {
        int[] merge = new int[end - start];

        int i = start, j = mid, k = 0;

        while(i < mid && j < end) {
            if(arr[i] <= arr[j]) {
                merge[k++] = arr[i++];
            }else {
                merge[k++] = arr[j++];
            }
        }

        while(i < mid) {
            merge[k++] = arr[i++];
        }
        while(j < end) {
            merge[k++] = arr[j++];
        }

        for(int l = 0; l < merge.length; l++) {
            arr[start + l] = merge[l];
        }
    }

}
