package BST;

import Tree.TreeNode;

class Solution538 {
    int sum=0;
    public TreeNode convertBST(TreeNode root) {
        if(root==null)return root;
        convertBST(root.right);
        sum+=root.val;
        root.val=sum;
        convertBST(root.left);
        return root;
    }
}
public class BST_Med_538_Convert_BST_to_Greater_Tree {
    public static void main(String[] args) {

    }
}
