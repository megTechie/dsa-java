public class Codec {
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        preorder(root, sb);
        return sb.toString();
    }
  
    private void preorder(TreeNode root, StringBuilder sb){
        if(root == null){
            sb.append("N,");
            return;
        }
        sb.append(root.val).append(",");

        preorder(root.left, sb);
        preorder(root.right, sb);
    }

    // Decodes your encoded data to tree.
    int i = 0;

    public TreeNode deserialize(String data) {
        String[] arr = data.split(",");
        i = 0;
        return construct(arr);
    }
  
    private TreeNode construct(String[] arr){
        if(arr[i].equals("N")){
            i++;
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(arr[i]));
        i++;

        root.left = construct(arr);
        root.right = construct(arr);

        return root;
    }
}
