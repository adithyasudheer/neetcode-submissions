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
    boolean validate(TreeNode root, int l, int r)
    {
        if(root==null)
            return true;
        if(root.val<=l || root.val>=r)
            return false;
        return validate(root.left,l,root.val) && validate(root.right,root.val,r);
    }
    public boolean isValidBST(TreeNode root) 
    {
        return validate(root,Integer.MIN_VALUE,Integer.MAX_VALUE);    
    }
}
