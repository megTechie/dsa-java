class Solution {
    public int rangeSumBST(TreeNode root, int low, int high) {
        int ans = 0;
        if(root == null) return ans;

        if(root.val >= low && root.val <= high){
            ans += root.val;
            ans += rangeSumBST(root.left, low, high);
            ans += rangeSumBST(root.right, low, high);
        }
        else if(root.val > low){ 
            ans += rangeSumBST(root.left, low, high);
        }
        else if(root.val < high){
            ans += rangeSumBST(root.right, low, high);
        }
        return ans;
    }
}
