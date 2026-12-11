/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode sabkabaap = root;
        while(sabkabaap != null){

            if(p.val < sabkabaap.val && q.val < sabkabaap.val){
                sabkabaap = sabkabaap.left;
            }else if( p.val > sabkabaap.val && q.val > sabkabaap.val){
                sabkabaap = sabkabaap.right;
            }else {
                return sabkabaap;
            }
        }
        return null;
    }
}