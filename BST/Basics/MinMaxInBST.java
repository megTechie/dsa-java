class Solution {
    public int[] findMinMax(TreeNode root) {
        if (root == null) return new int[0];

        int[] ans = new int[2];
        
        TreeNode curr = root;
        while(curr.left != null){
            curr = curr.left;
        }
        ans[0] = curr.val;

        curr = root;
        while(curr.right != null){
            curr = curr.right;
        }
        ans[1] = curr.val;

        return ans;
    }
}
