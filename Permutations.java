/*
 * Question: Permutations (Recursion / Backtracking)
 * Given an array of distinct integers, return all possible
 * permutations (arrangements) of its elements, in any order.
 *
 * Sample Input: nums = [1, 2, 3]
 * Sample Output:
 * [1, 2, 3]
 * [1, 3, 2]
 * [2, 1, 3]
 * [2, 3, 1]
 * [3, 1, 2]
 * [3, 2, 1]
 */
import java.util.ArrayList;
import java.util.List;

public class Permutations {
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] nums, boolean[] used,
                                  List<Integer> current,
                                  List<List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current)); // copy the finished arrangement
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            used[i] = true;          // choose nums[i]
            current.add(nums[i]);
            backtrack(nums, used, current, result);
            current.remove(current.size() - 1); // undo the choice
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        for (List<Integer> permutation : permute(nums)) {
            System.out.println(permutation);
        }
    }
}
