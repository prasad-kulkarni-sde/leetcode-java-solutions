package Tree;
class Solution1022 {
    public void solve(int[]arr,TreeNode root,StringBuilder a){
        if(root==null)return;
        if(root.left==null && root.right==null){
            a.append(root.val);
            arr[0]+=Integer.parseInt(String.valueOf(a),2);
            a.deleteCharAt(a.length()-1);
        }

        a.append(root.val);
        solve(arr,root.left,a);
        solve(arr,root.right,a);

        a.deleteCharAt(a.length()-1);
    }
    public int sumRootToLeaf(TreeNode root) {
        int[]arr= new int[1];
        solve(arr,root,new StringBuilder());
        return arr[0];

    }
}
public class Tree_1022_Sum_of_Root_To_Leaf_Binary_Numbers {
}
