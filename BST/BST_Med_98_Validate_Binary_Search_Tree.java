package BST;

import Tree.TreeNode;

class Solution98 {
    public boolean solve(TreeNode root, long min, long max){
        if(root==null)return true;
        if(root.val<=min || root.val>=max)return false;

        return solve(root.left,min,root.val)&&  solve(root.right,root.val,max);
    }
    public boolean isValidBST(TreeNode root) {

        return solve(root,Long.MIN_VALUE,Long.MAX_VALUE);



    }
}
public class BST_Med_98_Validate_Binary_Search_Tree {
    public static void main(String[] args) {

    }
}
