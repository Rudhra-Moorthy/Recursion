package array_based_recursion;

import java.util.ArrayList;
import java.util.List;

public class Subset {

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        List<List<Integer>> subsets = subsets(nums);
        System.out.println(subsets);
    }

    private static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        helper(nums, 0, new ArrayList<>(), res);
        return res;

    }

    private static void helper(int[] nums, int i, List<Integer> curr, List<List<Integer>> res) {

        if(i == nums.length) {
            res.add(new ArrayList<>(curr));
            return;
        }

        curr.add(nums[i]);
        helper(nums, i + 1, curr, res);

        curr.removeLast();
        helper(nums, i + 1, curr, res);
    }
}
