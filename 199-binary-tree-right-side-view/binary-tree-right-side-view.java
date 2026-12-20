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
        if(root == null)
            return new LinkedList<>();
        List<Integer> list = new ArrayList<>();
        Queue<TreeNode> q =  new LinkedList<>();
         q.add(root);
        while(!q.isEmpty()){
            int size = q.size();
            for( int index = 1; index <= size; index++){
                TreeNode node = q.poll();

                if(index == 1)
                  list.add(node.val);
                  
                if(node.right != null)
                    q.add(node.right);

                if(node.left != null)
                    q.add(node.left);
            }
        }
        return list;

    }
}