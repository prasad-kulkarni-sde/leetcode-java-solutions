package BST;

import Tree.TreeNode;

class Solution701 {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root==null)return new TreeNode(val);
        TreeNode temp=root,prev=root;
        while(temp!=null){
            prev=temp;
            temp= temp.val<val?temp.right:temp.left;
        }
        if(prev.val<val)prev.right= new TreeNode(val);
        else prev.left= new TreeNode(val);
        return root;

    }
}
public class BST_Med_701_Insert_into_a_Binary_Search_Tree {
    public static void main(String[] args) {

    }
}
