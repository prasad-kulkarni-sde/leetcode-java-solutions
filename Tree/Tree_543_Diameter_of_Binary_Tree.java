package Tree;
class Solution543 {
    public int solve(TreeNode root,int[]arr){
        if(root==null)return 0;
        int l= solve(root.left,arr);
        int r= solve(root.right,arr);
        arr[0]=Math.max(arr[0],l+r);
        return 1+Math.max(l,r);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        int[]arr= new int[1];
        solve(root,arr);
        return arr[0];

    }
}
public class Tree_543_Diameter_of_Binary_Tree {
    public static void main(String[] args) {

    }
}
