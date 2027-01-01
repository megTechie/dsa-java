class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;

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
        
        int dis = 0;
        HashSet<TreeNode> visited = new HashSet<>();

        q.add(target);
        visited.add(target);

        while(!q.isEmpty() && dis < k){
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

            dis++;
        }

        while(!q.isEmpty()){
            ans.add(q.remove().val);
        }

        return ans;
    }
}
