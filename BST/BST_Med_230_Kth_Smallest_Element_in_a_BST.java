package BST;

import Tree.TreeNode;

class Solution230 {
    static int k2;
    static int ans;
    public int kthSmallest(TreeNode root, int k) {
        k2=k;
        ans=-1;
        inorder(root);
        return ans;
    }
    public void inorder(TreeNode root){
        if(root==null || k2==0)return;
        inorder(root.left);
        k2--;
        if(k2==0)ans=root.val;
        inorder(root.right);
    }
}
public class BST_Med_230_Kth_Smallest_Element_in_a_BST {
    public static void main(String[] args) {

    }
}
