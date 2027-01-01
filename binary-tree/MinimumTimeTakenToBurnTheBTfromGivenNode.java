class Solution {
    public int timeToBurnTree(TreeNode root, int start) {
        int time = 0;
        if(root == null) return time;

        Queue<TreeNode> q = new LinkedList<>();
        HashMap<TreeNode, TreeNode> parent = new HashMap<>();

        q.add(root);
        while(!q.isEmpty()){
            TreeNode curr = q.remove();

            if(curr.left != null){
                q.add(curr.left);
                parent.put(curr.left, curr);
            }
            if(curr.right != null){
                q.add(curr.right);
                parent.put(curr.right, curr);
            }
        }

        HashSet<TreeNode> visited = new HashSet<>();

        root = preorder(root, start);
        q.add(root);
        visited.add(root);

        while(!q.isEmpty()){
            int size = q.size();

            for(int i = 0; i < size; i++){
                TreeNode curr = q.remove();
                TreeNode p = parent.get(curr);

                if(curr.left != null && !visited.contains(curr.left)){ //left
                    q.add(curr.left);
                    visited.add(curr.left);
                }
                if(curr.right != null && !visited.contains(curr.right)){ // right
                    q.add(curr.right);
                    visited.add(curr.right);
                }
                if(p != null && !visited.contains(p)){ // parent
                    q.add(p);
                    visited.add(p);
                }
            }

            if(!q.isEmpty()) time++;
        }

        return time;
    }
    private TreeNode preorder(TreeNode root, int start){
        if(root == null) return null;
        if(root.data == start) return root;

        TreeNode left = preorder(root.left, start);
        if(left != null) return left;
        return preorder(root.right, start);
    }
}
