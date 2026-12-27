/*
 * Question: Given an array of integers, find the next greater element for
 * every element. The next greater element is the first element to its right
 * that is strictly greater than it. If no such element exists, print -1.
 *
 * Sample Input:
 * arr = [4, 5, 2, 10, 8]
 *
 * Sample Output:
 * 5 10 10 -1 -1
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class NextGreaterElement {
    public static int[] nextGreater(int[] arr) {
        int[] result = new int[arr.length];
        Deque<Integer> stack = new ArrayDeque<>(); // indices with decreasing values

        for (int i = arr.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] <= arr[i]) {
                stack.pop();
            }
            result[i] = stack.isEmpty() ? -1 : arr[stack.peek()];
            stack.push(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 10, 8};
        int[] result = nextGreater(arr);

        for (int i = 0; i < result.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(result[i]);
        }
        System.out.println();
    }
}
