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
    public int maxDepth(TreeNode root) {
        //Base case - null node
        if(root == null)
            return 0;

        //Base case - leaf node (depth is 1)
        if(root.left == null && root.right == null)
            return 1;
        
        //Both children exist
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
