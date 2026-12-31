class Solution {
    int maxi = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        maxi = Integer.MIN_VALUE;
        maxPathDown(root);
        return maxi;
    }

    private int maxPathDown(TreeNode node) {
        if(node == null) return 0;

        int left = Math.max(0, maxPathDown(node.left)); // for -ve value, the node will consider 0
        int right = Math.max(0, maxPathDown(node.right));

        maxi = Math.max(maxi, left + right + node.val);

        return Math.max(left, right) + node.val;
    }
}
