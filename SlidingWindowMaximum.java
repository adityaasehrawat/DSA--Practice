/*
 * Question: Sliding Window Maximum (Queue / Deque)
 * Given an array nums and a window size k, print the maximum value in
 * every contiguous subarray (window) of size k, from left to right.
 * Use a deque that stores indices in decreasing order of their values,
 * so the front always holds the current window maximum.
 *
 * Sample Input:
 * nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
 *
 * Sample Output:
 * 3 3 5 5 6 7
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class SlidingWindowMaximum {

    static int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>(); // indices, values decreasing

        for (int i = 0; i < n; i++) {
            // Remove indices that have left the window
            if (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            // Remove smaller values from the back; they can never be maximum
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            // Once the first full window is formed, record its maximum
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        int[] result = maxSlidingWindow(nums, k);
        for (int i = 0; i < result.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(result[i]);
        }
        System.out.println();
    }
}
