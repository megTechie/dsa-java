class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = inorder.length;
        return build(0, n-1, 0, n-1, preorder, inorder);
    }
    private TreeNode build(int pLo, int pHi, int iLo, int iHi, int[] preorder, int[] inorder){
        if(pLo > pHi) return null;
        int val = preorder[pLo];
        TreeNode root = new TreeNode(val);
        
        int idx = 0;
        for(int i = iLo; i <= iHi; i++){ // locating root in inorder[] array
            if(inorder[i] == val){
                idx = i;
                break;
            }
        }
        int cnt = idx - iLo;

        root.left = build(pLo + 1, pLo + cnt, iLo, idx - 1, preorder, inorder);
        root.right = build(pLo + cnt + 1, pHi, idx + 1, iHi, preorder, inorder);
        return root;
    }
}
