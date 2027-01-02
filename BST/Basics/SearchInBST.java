// RECURSIVE
class Solution {
    public TreeNode searchBST(TreeNode root, int target) {
        if(root == null) return null;
        if(root.val == target) return root;
        else if(root.val > target) return searchBST(root.left, target);
        return searchBST(root.right, target);
    }
}
// ITERATIVE
class Solution {
    public TreeNode searchBST(TreeNode root, int target) {
        while(root != null) {
            if(root.val == target) return root;
            else if(root.val > target) root = root.left;
            else root = root.right;
        }
        return null;
    }
}
