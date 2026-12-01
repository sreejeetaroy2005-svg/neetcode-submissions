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
    int diameter=-1;
    public int diameterOfBinaryTree(TreeNode root) 
    {
        int max=-1;
        int get=getans(root,max);
        return diameter;
        
    }
    int getans(TreeNode node,int max)
    {
        if(node==null)
        return 0;
        int curr=getans(node.left,max)+getans(node.right,max);
        diameter=Math.max(curr,diameter);
        return 1+Math.max(getans(node.left,max),getans(node.right,max));

    }
}
