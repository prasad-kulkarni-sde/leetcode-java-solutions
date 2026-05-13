package Tree;
class Solution1302 {
    public void solve(TreeNode root,int[]arr,int min){
        if(root==null)return;


        solve(root.left,arr,min-1);

        solve(root.right,arr,min-1);

        if(min==arr[1]){
            arr[0]+=root.val;
        }
        else if(min<arr[1]){
            arr[1]=min;
            arr[0]=root.val;
        }


    }
    public int deepestLeavesSum(TreeNode root) {
        int[]arr= new int[2];
        TreeNode temp=root;
        solve(temp,arr,0);
        return arr[0];

    }
}
public class Tree_Med_1302_Deepest_Leaves_Sum {
    public static void main(String[] args) {

    }
}
