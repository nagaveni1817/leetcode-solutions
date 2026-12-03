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
    HashSet<Integer> set=new HashSet<>();
    public boolean findTarget(TreeNode root, int k) {
      return check(root,k,set);
    }
    public boolean check(TreeNode root,int k, HashSet<Integer> set){
        if(root==null) return false;
        int needed=k-root.val;
        if(set.contains(needed)){
            return true;
        }
        set.add(root.val);
        boolean left=check(root.left,k,set);
        boolean right=check(root.right,k,set);
        return left||right;
    }
}