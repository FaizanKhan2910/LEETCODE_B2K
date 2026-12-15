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
       boolean ans = true;
        TreeNode prev = null;
    public boolean isValidBST(TreeNode root) {
         
            ino(root);
            return ans;

    }
    public void ino(TreeNode root){
        

        if(root == null){
            return;
        }

        ino(root.left);
        if(prev == null){
            prev = root;
        }else{
            if(root.val <= prev.val)
            {
                ans = false;
            }
             prev = root;
        }
        ino(root.right);
    }
}