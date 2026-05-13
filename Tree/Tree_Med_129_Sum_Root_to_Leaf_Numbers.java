package Tree;
class Solution129 {
    public void solve(int[]arr, TreeNode root){
        if(root==null)return;
        if(root.left==null && root.right==null){
            arr[0]=arr[0]*10+root.val;
            arr[1]+=arr[0];
            arr[0]/=10;
            return;
        }


        arr[0]=arr[0]*10 +root.val;

        solve(arr,root.left);
        solve(arr,root.right);

        arr[0]/=10;

        return;

    }
    public int sumNumbers(TreeNode root) {
        int[]arr= new int[2];
        solve(arr,root);
        return arr[1];

    }
}
public class Tree_Med_129_Sum_Root_to_Leaf_Numbers {
    public static void main(String[] args) {
        System.out.println(Integer.parseInt(String.valueOf(1011),2));

    }
}
