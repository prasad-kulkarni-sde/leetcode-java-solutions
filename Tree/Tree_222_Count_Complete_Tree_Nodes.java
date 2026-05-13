package Tree;
class Solution222 {
    public int countNodes(TreeNode root) {
        if(root==null)return 0;

        int l= getLHeight(root.left);
        int r= getRHeight(root.right);


        if(l==r)return ((2<<(l))-1);

        return countNodes(root.left)+countNodes(root.right)+1;

    }

    private int getRHeight(TreeNode root) {
        int count=0;
        while(root.right!=null){
            count++;
            root=root.right;
        }
        return count;
    }

    private int getLHeight(TreeNode root) {
        int count=0;
        while(root.left!=null){
            count++;
            root=root.left;
        }
        return count;
    }
}
public class Tree_222_Count_Complete_Tree_Nodes {
    public static void main(String[] args) {

    }
}
