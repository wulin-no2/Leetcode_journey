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
    public boolean isValidBST(TreeNode root) {
        // if we go down this tree
        // the parent gives it's left kid and right kid a limit
        // make sure every kid meets the limit from its ancester
        return isValid(root, Long.MAX_VALUE, Long.MIN_VALUE);
    }
    public boolean isValid(TreeNode node, long upper, long lower){
        if(node == null) return true;
        if(node.val >= upper || node.val <= lower) return false;
        boolean left = isValid(node.left, node.val, lower);
        boolean right = isValid(node.right, upper, node.val);
        return left && right;
    }
}