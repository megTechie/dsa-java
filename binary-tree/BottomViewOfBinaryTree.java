class Pair{
    Node node;
    int level;

    Pair(Node node, int level){
            this.node = node;
            this.level = level;
        }
    
}
class Solution {
    public ArrayList<Integer> bottomView(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        if(root == null) return ans;
        
        TreeMap<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        
        q.add(new Pair(root, 0));
        
        while(!q.isEmpty()){
            Pair curr = q.remove();
            map.put(curr.level, curr.node.data);
            
            
            if(curr.node.left != null) q.add(new Pair(curr.node.left, curr.level - 1));
            if(curr.node.right != null) q.add(new Pair(curr.node.right, curr.level + 1));
        }
        ans.addAll(map.values());
        return ans;
        
    }
}
