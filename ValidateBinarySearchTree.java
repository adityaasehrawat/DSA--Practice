/*
 * Question: Given the root of a binary tree, check whether it is a valid
 * binary search tree (BST). In a valid BST, every value in the left subtree
 * of a node is smaller than the node's value, and every value in the right
 * subtree is greater than the node's value.
 *
 * Sample Input:
 *        5
 *       / \
 *      1   4
 *         / \
 *        3   6
 *
 * Sample Output:
 * false
 *
 * Explanation: Node 3 is in the right subtree of 5, so it must be greater
 * than 5, but 3 is smaller. Checking only parent-child pairs would miss this.
 */

public class ValidateBinarySearchTree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // Each node must stay inside the (low, high) range inherited from ancestors.
    static boolean isValid(TreeNode node, long low, long high) {
        if (node == null) {
            return true;
        }
        if (node.val <= low || node.val >= high) {
            return false;
        }
        return isValid(node.left, low, node.val)
                && isValid(node.right, node.val, high);
    }

    static boolean isValidBST(TreeNode root) {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.right.left = new TreeNode(3);
        root.right.right = new TreeNode(6);

        System.out.println(isValidBST(root));
    }
}
