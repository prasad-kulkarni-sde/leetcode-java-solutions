package Tree;
class Solution513 {
    public void solve(TreeNode root,int[]arr,int min){
        if(root==null)return;

        solve(root.left,arr,min-1);

        solve(root.right,arr,min-1);

        if(arr[0]>min){
            arr[0]=min;
            arr[1]=root.val;
        }
    }
    public int findBottomLeftValue(TreeNode root) {

        if(root.left==null && root.right==null)return root.val;
        int[]arr= new int[2];
        solve(root,arr,0);
        return arr[1];

    }
}
public class Tree_Med_513_Find_Bottom_Left_Tree_Value {
    public static void main(String[] args) {

    }
}
