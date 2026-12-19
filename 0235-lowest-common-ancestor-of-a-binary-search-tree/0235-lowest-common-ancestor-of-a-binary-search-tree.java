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
        // for bst if we do inorder ,we got a increasing array, but here we're not using inorder
        // node.val <= big && node.val >= small
        int small = Math.min(p.val, q.val);
        int big = Math.max(p.val, q.val);
        TreeNode node = searchNode(root, small, big);
        return node;
    }
    public TreeNode searchNode(TreeNode root, int small, int big){
        if(root == null) return null;
        if(root.val > big) return searchNode(root.left, small, big);
        if(root.val < small) return searchNode(root.right, small, big);
        return root;
    }
}