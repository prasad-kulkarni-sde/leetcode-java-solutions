package Tree;
class Solution124 {
    public int solve(TreeNode root,int[]arr){
        if(root==null)return 0;

        int l= Math.max(0,solve(root.left,arr));
        int r= Math.max(0,solve(root.right,arr));

        arr[0]=Math.max(root.val+l+r,arr[0]);

        return root.val+ Math.max(l,r);
    }
    public int maxPathSum(TreeNode root) {
        int[]arr= new int[1];
        arr[0]=Integer.MIN_VALUE;
        solve(root,arr);
        return arr[0];

    }
}
public class Tree_Hard_124_Binary_Tree_Maximum_Path_Sum {
    public static void main(String[] args) {

    }
}
