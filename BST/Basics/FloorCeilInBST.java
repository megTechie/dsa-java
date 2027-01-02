class Solution {
    public List<Integer> floorCeilOfBST(TreeNode root, int key) {
        List<Integer> list = new ArrayList<>();

        list.add(-1);
        list.add(-1);

        helper(root, key, list);

        return list;
    }
    public void helper(TreeNode root, int key, List<Integer> list) {
        if(root == null) return;

        if(root.val == key) {
            list.set(0, root.val);
            list.set(1, root.val);
            return;
        }

        if(key > root.val) {
            list.set(0, root.val);
            helper(root.right, key, list);
        }
        else if(key < root.val) {
            list.set(1, root.val);
            helper(root.left, key, list);
        }
    }
}
