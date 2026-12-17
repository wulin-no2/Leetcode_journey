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
    List<Integer> list = new ArrayList<>();
    public int kthSmallest(TreeNode root, int k) {
        // bst, if we do dfs inOrder, we got a non-decending int array
        dfs(root);
        return list.get(k - 1);
    }
    public void dfs(TreeNode root){
        if(root == null) return;
        if(root.left != null) dfs(root.left);
        list.add(root.val);
        if(root.right != null)dfs(root.right);
    }
}