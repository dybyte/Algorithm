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
    public List<Integer> rightSideView(TreeNode root) {
        //dfs
        List<Integer> answer = new ArrayList<>();
        dfs(answer,root,0);
        return answer;
    }

    void dfs(List<Integer> answer, TreeNode treeNode, int depth){
        if(treeNode == null) return;

        if(answer.size() == depth) answer.add(treeNode.val);

        dfs(answer, treeNode.right, depth+1);
        dfs(answer, treeNode.left, depth+1);
    }
}