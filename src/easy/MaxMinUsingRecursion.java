package easy;

import java.util.ArrayList;

public class MaxMinUsingRecursion {

    public static void main(String[] args) {
        int[] arr = {1, 4, -5, 9, -4, 8, 6};
        ArrayList<Integer> res = findMinMax(arr);
        System.out.println(res);
    }

    private static ArrayList<Integer> findMinMax(int[] arr) {
        return findMinMaxRes(arr, arr.length - 1);
    }

    private static ArrayList<Integer> findMinMaxRes(int[] arr, int index) {

        if(index == 0) {
            ArrayList<Integer> base = new ArrayList<>();
            base.add(arr[index]);
            base.add(arr[index]);
            return base;
        }

        ArrayList<Integer> res = findMinMaxRes(arr, index - 1);

        // Update Min
        if(arr[index] < res.getFirst()) {
            res.set(0, arr[index]);
        }
        // Update Max
        if(arr[index] > res.get(1)) {
            res.set(1, arr[index]);
        }

        return res;

    }

}
