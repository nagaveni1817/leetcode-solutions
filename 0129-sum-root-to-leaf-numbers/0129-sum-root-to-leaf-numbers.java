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
    int total = 0;

    public int sumNumbers(TreeNode root) {
        calculate(root, 0);
        return total;
    }

    public void calculate(TreeNode root, int currentNum) {

        if (root == null) {
            return;
        }
        currentNum = currentNum * 10 + root.val;
        if (root.left == null && root.right == null) {
            total += currentNum;
            return;
        }
        calculate(root.left, currentNum);
        calculate(root.right, currentNum);
    }
}
