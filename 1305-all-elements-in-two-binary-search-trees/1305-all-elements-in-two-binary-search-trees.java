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
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        List<Integer> list1=new ArrayList<>();
        List<Integer> list2=new ArrayList<>();
        List<Integer> merged=new ArrayList<>();
    
   
       
        inorder1(root1,list1);
        inorder2(root2,list2);
        int i=0; 
        int j=0;
        
        while(i<list1.size() && j<list2.size()){
        if(list1.get(i)<list2.get(j)){
            merged.add(list1.get(i));
            i++;
        }
        else{
            merged.add(list2.get(j));
            j++;
        }
        }
        while(i<list1.size()){
            merged.add(list1.get(i));
            i++;
            
        }
        while(j<list2.size()){
            merged.add(list2.get(j));
            j++;
            
        }
        return merged;
        

    }
    public void inorder1(TreeNode root1,List<Integer> list1){
        if(root1==null) return;
        inorder1(root1.left,list1);
        list1.add(root1.val);
        inorder1(root1.right,list1);
    }
     public void inorder2(TreeNode root2,List<Integer> list2){
        if(root2==null) return;
        inorder2(root2.left,list2);
        list2.add(root2.val);
        inorder2(root2.right,list2);
    }
    }
