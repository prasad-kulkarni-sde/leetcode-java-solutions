package Tree;

class Solution1315 {
    public void solve(TreeNode root,int[]arr){
        if(root==null)return;

        if(root.val%2==0){
            if(root.left!=null){
                if(root.left.left!=null)arr[0]+=root.left.left.val;
                if(root.left.right!=null)arr[0]+=root.left.right.val;
            }
            if(root.right!=null){
                if(root.right.left!=null)arr[0]+=root.right.left.val;
                if(root.right.right!=null)arr[0]+=root.right.right.val;
            }
        }

        solve(root.left,arr);
        solve(root.right,arr);


    }

    public int sumEvenGrandparent(TreeNode root) {
        int[]arr= new int[1];
        solve(root,arr);
        return arr[0];

    }
}
public class Tree_Med_1315_Sum_of_Nodes_with_Even_Valued_Grandparent {
    public static void main(String[] args) {

    }
}
