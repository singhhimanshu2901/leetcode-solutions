class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> l = new ArrayList<>();
        if(root==null)
            return l;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int n = q.size();
            List<Integer> l1 = new ArrayList<>();
            for(int i=0 ; i<n ; i++){
                TreeNode curr = q.poll();
                l1.add(curr.val);
                if(curr.left!=null)
                    q.offer(curr.left);
                if(curr.right!=null)
                    q.offer(curr.right);
            }
            l.add(l1);
        } 
        return l;
    }
}