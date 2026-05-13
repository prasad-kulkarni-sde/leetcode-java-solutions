package Tree;
class Solution110 {
    public int solve(TreeNode root){
        if(root==null)return 0;

        int l= solve(root.left);
        int r= solve(root.right);

        if(l==-1 || r==-1)return -1;
        if(Math.abs(l-r)>1)return -1;

        return 1+Math.max(l,r);
    }
    public boolean isBalanced(TreeNode root) {

        return solve(root)!=-1;

    }
}
public class Tree_110_Balanced_Binary_Tree {
    public static void main(String[] args) {

    }
}
