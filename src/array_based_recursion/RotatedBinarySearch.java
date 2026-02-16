package array_based_recursion;

public class RotatedBinarySearch {

    public static void main(String[] args) {
        int[] arr = {5, 6, 7, 8, 9, 1, 2, 3};
        int target = 9;
        System.out.println(rotatedBinarySearch(arr, target));
    }

    private static int rotatedBinarySearch(int[] arr, int target) {
        return search(arr, target, 0, arr.length - 1);
    }

    private static int search(int[] arr, int target, int start, int end) {

        if(start > end) {
            return -1;
        }

        int mid = start + (end - start) / 2;

        // If the target is at the mid, return mid.
        if(arr[mid] == target) {
            return mid;
        }
        // If the element at start is less than or equal to the element at mid, then the target lies between the start and mid.
        if(arr[start] <= arr[mid]) {
            // If the target is greater than the element at start and less than the element at mid, then move the end to mid - 1,
            if(target >= arr[start] && target <= arr[mid]) {
                return search(arr, target, start, mid - 1);
            }
            // else move the start to mid + 1.
            else {
                return search(arr, target, mid + 1, end);
            }
        }
        // If the target is greater than or equal to the element at mid and less than or equal to the element at end, then move the start to mid + 1.
        if(target >= arr[mid] && target <= arr[end]) {
            return search(arr, target, mid + 1, end);
        }
        // else, move the end to mid - 1.
        return search(arr, target, start, mid - 1);

    }

}
