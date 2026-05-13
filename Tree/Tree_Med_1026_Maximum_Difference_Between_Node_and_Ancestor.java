package Tree;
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
class Solution1026 {
    public void solve(TreeNode root,int[]arr,int big,int small){
        if(root==null)return;

        big=Math.max(big,root.val);
        small=Math.min(small,root.val);
        arr[0]=Math.max(arr[0],big-small);

        solve(root.left,arr,big,small);
        solve(root.right,arr,big,small);

    }
    public int maxAncestorDiff(TreeNode root) {
        int[]arr= new int[1];
        solve(root,arr,0,Integer.MAX_VALUE);
        return arr[0];

    }
}
public class Tree_Med_1026_Maximum_Difference_Between_Node_and_Ancestor {
    public static void main(String[] args) {

    }
}
