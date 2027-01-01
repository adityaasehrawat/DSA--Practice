/*
 * Question: Given an integer array nums and an integer k, return the
 * k-th largest element in the array. Note that it is the k-th largest
 * element in sorted order, not the k-th distinct element.
 *
 * Sample Input: nums = [3, 2, 1, 5, 6, 4], k = 2
 * Sample Output: 5
 */

import java.util.PriorityQueue;

public class KthLargestElement {
    public static int findKthLargest(int[] nums, int k) {
        // Min-heap holding the k largest elements seen so far.
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll(); // Remove the smallest of the k + 1.
            }
        }

        // The smallest among the k largest is the k-th largest overall.
        return minHeap.peek();
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;
        System.out.println(findKthLargest(nums, k)); // Output: 5
    }
}
