package array_based_recursion;

import java.util.ArrayList;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {3, 2, 1, 18, 9};
        int[] arr1 = {4, 2, 3, 4, 4, 7};
        int target = 8;
        System.out.println("The target(" + target + ") at " + linearSearch(arr, target) + "th index.");
        System.out.println("is " + target + " present in the given array ? -> " + helperBool(arr, target, 0));

        System.out.println("The target element at " + findAllIndexes(arr1, 4, 0, new ArrayList<Integer>()));
    }

    private static int linearSearch(int[] arr, int target) {
        return helper(arr, target, 0);
    }

    private static int helper(int[] arr, int target, int index) {
        if(index == arr.length) {
            return -1;
        }
        if(arr[index] == target) {
            return index;
        }
        return helper(arr, target, index + 1);
    }

    private static boolean helperBool(int[] arr, int target, int index) {
        if(index == arr.length) {
            return false;
        }
        return arr[index] == target || helperBool(arr, target, index + 1);
    }

    static ArrayList<Integer> findAllIndexes(int[] arr, int target, int index, ArrayList<Integer> list) {

        if(index == arr.length) {
            return list;
        }

        if(target == arr[index]) {
            list.add(index);
        }
        return findAllIndexes(arr, target, index + 1, list);

    }

}
