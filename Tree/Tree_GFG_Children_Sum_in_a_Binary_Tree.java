package Tree;
class Solution_GFG_05 {
    public boolean isSumProperty(TreeNode root) {
        if(root==null)return true;

        if(root.left!=null && root.right!=null &&
                root.left.val+root.right.val!=root.val)return false;

        else if(root.right==null && root.left!=null && root.left.val!=root.val)return false;
        else if(root.right!=null && root.left==null &&root.right.val!=root.val)return false;

        return isSumProperty(root.left) && isSumProperty(root.right);



    }
}
public class Tree_GFG_Children_Sum_in_a_Binary_Tree {
    public static void main(String[] args) {
        
    }
}
