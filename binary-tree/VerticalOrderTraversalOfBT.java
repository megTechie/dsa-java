class Solution {
    List<int[]> list = new ArrayList<>();

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        dfs(root, 0, 0);

        Collections.sort(list, (a, b) -> {
            if(a[0] != b[0])
                return a[0] - b[0];

            if(a[1] != b[1])
                return a[1] - b[1];

            return a[2] - b[2];
        });

        List<List<Integer>> ans = new ArrayList<>();

        int prevCol = Integer.MIN_VALUE;

        for(int i = 0; i < list.size(); i++){
            int[] node = list.get(i);

            if(node[0] != prevCol){
                ans.add(new ArrayList<>());
                prevCol = node[0];
            }

            ans.get(ans.size() - 1).add(node[2]);
        }

        return ans;
    }
    private void dfs(TreeNode root, int level, int ver){
        if(root == null) return;
        list.add(new int[]{ver, level, root.val});

        dfs(root.left, level+1, ver-1);
        dfs(root.right, level+1, ver+1);
    }
}
