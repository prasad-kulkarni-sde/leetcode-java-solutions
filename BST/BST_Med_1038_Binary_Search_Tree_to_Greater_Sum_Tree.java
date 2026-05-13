package BST;

import Tree.TreeNode;

class Solution1038 {
    int sum=0;
    public TreeNode bstToGst(TreeNode root) {
        if(root==null)return root;
        bstToGst(root.right);
        sum+=root.val;
        root.val=sum;
        bstToGst(root.left);
        return root;
    }
}
public class BST_Med_1038_Binary_Search_Tree_to_Greater_Sum_Tree {
    public static void main(String[] args) {

    }
}
