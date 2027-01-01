/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    static List<Integer> ans = new ArrayList<>();
    public static void helper(TreeNode root , int d){
        if(root == null){
            return;
        }

        if(d == ans.size())ans.add(root.val);

        helper(root.right , d+1);
        helper(root.left , d+1);
    }
    public List<Integer> rightSideView(TreeNode root) {
        ans = new ArrayList<>();
        helper(root, 0);
        return ans;
    }
}