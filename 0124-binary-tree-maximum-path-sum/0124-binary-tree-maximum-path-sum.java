
class Solution {
    static int maxSum =Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        maxSum =Integer.MIN_VALUE;
        dfs(root);
        return maxSum;
    }
    public static int dfs(TreeNode root){
        if(root == null){
            return 0;
        }
        ////max so that to not take negative path sum so we taken 0 compared
        int leftSum  = Math.max(0, dfs(root.left));
        int rightSum  = Math.max(0, dfs(root.right));
        int a  = root.val + leftSum + rightSum;
        maxSum = Math.max(a, maxSum);
        return root.val + Math.max(leftSum, rightSum);///niche yeh hi return karna hai otherwise it will be not working as root.val + left and rightSum
    }
}