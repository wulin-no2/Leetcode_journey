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
        // find the first node that meets this limit[small, big]
        if(root == null) return null;
        int small = Math.min(p.val, q.val);
        int big = Math.max(p.val, q.val);
        return preOrder(root, small, big);
    }
    public TreeNode preOrder(TreeNode root, int small, int big){
        if(root == null) return root;
        if(root.val > big) return preOrder(root.left, small, big);
        if(root.val < small) return preOrder(root.right, small, big);
        return root;



    }
}