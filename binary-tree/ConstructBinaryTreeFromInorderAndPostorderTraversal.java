class Solution {
    public TreeNode buildTree(int[] in, int[] post) {
        int n = in.length;
        return build(0, n-1, 0, n-1, in, post);
    }
    private TreeNode build(int pLo, int pHi, int iLo, int iHi, int[] in, int[] post){
        if(pLo > pHi || iLo > iHi) return null;

        int val = post[pHi];
        TreeNode root = new TreeNode(val);

        int idx = 0;
        for(int i = iLo; i <= iHi; i++){
            if(in[i] == val) {
                idx = i;
                break;
            }
        }

        int cnt = idx - iLo;

        root.left = build(pLo, pLo + cnt - 1, iLo, idx - 1, in, post);
        root.right = build(pLo + cnt, pHi - 1, idx + 1, iHi, in, post);
        return root;
    }
}
