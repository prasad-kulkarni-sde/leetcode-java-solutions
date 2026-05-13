package BST;

import Tree.TreeNode;

class Solution700 {
    TreeNode prev=null;
    public void solve(TreeNode root,int val){
        if(root==null)return;
        if(root.val==val){
            prev=root;
            return;
        }

        if(root.val<val)searchBST(root.right,val);
        else if(root.val>val)searchBST(root.left,val);


    }
    public TreeNode searchBST(TreeNode root, int val) {
        if(root==null)return null;
        solve(root,val);
        return prev;



    }
}
public class BST_700_Search_in_a_Binary_Search_Tree {
    public static void main(String[] args) {

    }
}

/*
* class Solution{
* public TreeNode searchBST(TreeNode root, int val) {
*     while(root!=null && root.val!=val) root=val<root.val?root.next:root.right;
*
*
* }
*        }*/