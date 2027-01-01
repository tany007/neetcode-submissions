/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int kthSmallest(TreeNode root, int k) {
        int[] result = new int[2]; 
        inorderTraversal(root, k, result);
        return result[1];
    }

    private void inorderTraversal(TreeNode node, int k, int[] result) {
        if (node == null) {
            return;
        }

        inorderTraversal(node.left, k, result);

        result[0]++;
        if (result[0] == k) {
            result[1] = node.val;
            return;
        }

        inorderTraversal(node.right, k, result);
    }
}
