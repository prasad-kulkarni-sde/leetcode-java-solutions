package Tree;
class Solution104 {
    public int maxDepth(TreeNode root) {
        if(root==null)return 0;

        int l= maxDepth(root.left);
        int r= maxDepth(root.right);

        return 1+Math.max(l,r);

    }
}
public class Tree_104_Maximum_Depth_of_Binary_Tree {
    public static void main(String[] args) {

    }
}
