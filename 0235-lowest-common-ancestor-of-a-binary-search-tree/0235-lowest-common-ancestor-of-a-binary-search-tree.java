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
        // go down
        // if val >= small.val && val <= big.val then return node;
        if(root == null) return root;
        int small = Integer.MIN_VALUE;
        int big = Integer.MAX_VALUE;
        if(p.val <= q.val){
            small = p.val;
            big = q.val;
        } else{
            small = q.val;
            big = p.val;
        }
        return preOrder(root, small, big);
    }
    public TreeNode preOrder(TreeNode root, int small, int big){
        if(root == null) return root;
        if(root.val >= small && root.val <= big) return root;
        TreeNode left = preOrder(root.left, small, big); if(left != null) return left;
        TreeNode right = preOrder(root.right, small, big); return right;
    }
}