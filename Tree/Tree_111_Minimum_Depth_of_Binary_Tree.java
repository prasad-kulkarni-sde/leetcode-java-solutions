package Tree;
class Solution111 {
    public int minDepth(TreeNode root) {
        if(root==null)return 0;

        int l= minDepth(root.left);
        int r=minDepth(root.right);

        if(l==0)return 1+r;
        else if(r==0)return 1+l;
        return 1+ Math.min(l,r);

    }
}
public class Tree_111_Minimum_Depth_of_Binary_Tree {
    public static void main(String[] args) {

    }
}
