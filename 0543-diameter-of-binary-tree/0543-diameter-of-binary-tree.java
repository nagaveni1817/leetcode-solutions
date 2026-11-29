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
    int maxdia=0;
    public int diameterOfBinaryTree(TreeNode root) {
        
        checkheight(root);
        return maxdia;
    }
    public int checkheight(TreeNode root){
        if(root==null) return 0;
        int leftheight=checkheight(root.left);
        int rightheight=checkheight(root.right);
        maxdia=Math.max(maxdia,leftheight+rightheight);
        return 1+Math.max(leftheight,rightheight);
    }
}