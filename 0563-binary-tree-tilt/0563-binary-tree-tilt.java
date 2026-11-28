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
    public static int f(TreeNode root){
        if(root == null)return 0;
        final int lst =  f(root.left);
        final int rst =  f(root.right);
        sum += Math.abs(lst - rst);
        return root.val + lst + rst;
    }
    static int sum = 0;
    public int findTilt(TreeNode root) {
        sum =0;
        f(root);
        return sum;
    }
}