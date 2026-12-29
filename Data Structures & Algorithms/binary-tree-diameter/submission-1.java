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
    int diameter=0;
    int height(TreeNode root)
    {
        if(root==null)
            return 0;
        return 1+Math.max(height(root.left),height(root.right));
    }
    void dia(TreeNode root)
    {
        if(root==null)
            return;
        int l=height(root.left);
        int r=height(root.right);
        diameter=Math.max(diameter,1+l+r);
        dia(root.left);
        dia(root.right);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        dia(root);
        if(diameter==0)
            return 0;
        return diameter-1;
    }
}
