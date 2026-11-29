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
    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<Integer> current = new ArrayList<>();
        findPaths(root, targetSum, current);
        return result;
    }

    public void findPaths(TreeNode root, int targetSum,List<Integer> current) {

        if (root == null) {
            return;
        }
        current.add(root.val);
        if (root.left == null && root.right == null) {
            if (root.val == targetSum) {
                result.add(new ArrayList<>(current));
            }
        } else {
            int remainingSum = targetSum - root.val;

            findPaths(root.left, remainingSum, current);
            findPaths(root.right, remainingSum, current);
        }
        current.remove(current.size() - 1);
    }
}
