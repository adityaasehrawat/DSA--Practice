/*
 * Question: Search in a Rotated Sorted Array
 * Given an array of distinct integers that was sorted in ascending order
 * and then rotated at some unknown pivot, find the index of a target value.
 * Return -1 if the target is not present. Solve it in O(log n) time.
 *
 * Input format:
 * First line: n (number of elements)
 * Second line: n space-separated integers
 * Third line: target
 *
 * Sample Input:
 * 7
 * 4 5 6 7 0 1 2
 * 0
 *
 * Sample Output:
 * 4
 */
import java.util.Scanner;

public class SearchInRotatedSortedArray {

    public static int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            // One half of the array is always sorted.
            if (nums[low] <= nums[mid]) {
                // Left half is sorted.
                if (nums[low] <= target && target < nums[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                // Right half is sorted.
                if (nums[mid] < target && target <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int target = sc.nextInt();
        System.out.println(search(nums, target));
        sc.close();
    }
}
