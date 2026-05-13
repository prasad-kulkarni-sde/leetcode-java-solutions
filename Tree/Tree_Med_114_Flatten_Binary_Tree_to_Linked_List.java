package Tree;
class Solution114 {
    TreeNode prev=null;
    public void solve(TreeNode root){
        if(root==null)return;

        solve(root.right);

        solve(root.left);


        root.right=prev;
        root.left=null;
        prev=root;


    }
    public void flatten(TreeNode root) {

        TreeNode temp=root;

        solve(temp);




    }
}
public class Tree_Med_114_Flatten_Binary_Tree_to_Linked_List {
    public static void main(String[] args) {

    }
}
