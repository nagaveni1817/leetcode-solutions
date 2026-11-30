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
    int preind=0;
    HashMap<Integer,Integer> map=new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {
    for(int i=0; i<inorder.length;i++){
        map.put(inorder[i],i);
    }    
    return construct(preorder,0,inorder.length-1);
    }
    public TreeNode construct(int[] preorder, int start, int end){
        if(start>end) return null;
        int value=preorder[preind++];
        TreeNode node=new TreeNode(value);
        int mid=map.get(value);
       node.left= construct(preorder,start,mid-1);
        node.right=construct(preorder,mid+1,end);
        return node;
    }
}