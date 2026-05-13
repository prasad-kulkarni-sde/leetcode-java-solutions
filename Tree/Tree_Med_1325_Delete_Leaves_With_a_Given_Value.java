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
class Solution1325 {
    public void solve(TreeNode root,int target){
        if(root==null)return;





        removeLeafNodes(root.left,target);
        if(root.left==null  && root.right==null && root.val==target){
            root.val=1001;
            return;
        }

        if(root.left!=null &&root.left.val==1001)root.left=null;
        else if(root.right!=null &&root.right.val==1001)root.right=null;
        removeLeafNodes(root.right,target);


        if(root.left==null  && root.right==null && root.val==target){
            root.val=1001;
            return;
        }

        if(root.left!=null && root.left.val==1001)root.left=null;
        else if(root.right!=null && root.right.val==1001)root.right=null;
        if(root.left==null  && root.right==null && root.val==target){
            root.val=1001;
            return;
        }

    }
    public TreeNode removeLeafNodes(TreeNode root, int target) {


        TreeNode temp=root;
        solve(temp,target);
        if(root!=null && root.left==null  && root.right==null && root.val==1001)return null;

        return root;
    }
}
public class Tree_Med_1325_Delete_Leaves_With_a_Given_Value {
    public static void main(String[] args) {

    }
}
