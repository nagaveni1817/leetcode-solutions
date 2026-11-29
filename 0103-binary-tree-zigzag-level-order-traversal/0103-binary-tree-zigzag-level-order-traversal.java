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



 // left-> right list.add(cur.val);
 //right to left list.add(0,cur.val);
class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res=new ArrayList<>();
        if(root==null ) return res;
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        boolean lefttoright = true;
        while(!q.isEmpty()){
            List<Integer> list=new ArrayList<>();
            int size=q.size();
           
        for(int i=0; i<size; i++){
             TreeNode cur=q.poll();
             if(lefttoright){
                list.add(cur.val);

            }
            else{
                list.add(0,cur.val);
            }
            if(cur.left!=null){
                q.offer(cur.left);
            }
            if(cur.right!=null){
                q.offer(cur.right);

            } 
           
        }
         res.add(list);
            lefttoright=!lefttoright;
           
           
            
        }
        return res;
    }
}