class Solution {
    int max;
    public void solve(TreeNode root, int dist){
        if(root==null){
            max = Math.max(max, dist);
            return;
        }
        solve(root.left, dist+1);
        solve(root.right, dist+1);
    }
    public int maxDepth(TreeNode root) {
        max = 0;
        solve(root, 0);
        return max;
    }
}