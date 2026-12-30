class Pair {
    TreeNode first;
    int second;

    Pair(TreeNode first, int second){
        this.first = first;
        this.second = second;
    }
}

class Solution {
    List<List<Integer>> treeTraversal(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> preorder = new ArrayList<>();
        List<Integer> inorder = new ArrayList<>();
        List<Integer> postorder = new ArrayList<>();

        Stack<Pair> st = new Stack<>();

        if(root != null) st.push(new Pair(root, 1));

        while(!st.isEmpty()){
            Pair top = st.peek();

            if(top.second == 1){
                preorder.add(top.first.val);
                top.second++;

                if(top.first.left != null)
                    st.push(new Pair(top.first.left, 1));
            }
            else if(top.second == 2){
                inorder.add(top.first.val);
                top.second++;

                if(top.first.right != null)
                    st.push(new Pair(top.first.right, 1));
            }
            else{
                postorder.add(top.first.val);
                st.pop();
            }
        }

        ans.add(preorder);
        ans.add(inorder);
        ans.add(postorder);

        return ans;
    }
}
