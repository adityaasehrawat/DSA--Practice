/*
 * Question: Given an array of integers (which may contain negative numbers),
 * find the largest sum of any contiguous subarray. The subarray must contain
 * at least one element. Use Kadane's algorithm to solve it in O(n) time.
 *
 * Sample Input:
 * arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4}
 *
 * Sample Output:
 * Maximum subarray sum = 6
 * (The subarray {4, -1, 2, 1} gives the sum 6.)
 */
public class MaximumSubarraySum {

    static int maxSubarraySum(int[] arr) {
        int currentSum = arr[0];
        int maxSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            // Either extend the previous subarray or start a new one here.
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Maximum subarray sum = " + maxSubarraySum(arr));
    }
}
