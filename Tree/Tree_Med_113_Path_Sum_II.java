package Tree;

import java.util.ArrayList;
import java.util.List;

class Solution113 {
    public void solve(List<List<Integer>>list, List<Integer>list1, TreeNode root, int targetSum){
        if(root==null)return;


        if(targetSum-root.val==0 && root.left==null && root.right==null){
            list1.add(root.val);
            list.add(new ArrayList<>(list1));
            list1.removeLast();

        }

        list1.add(root.val);

        solve(list,list1,root.left,targetSum-root.val);
        solve(list,list1,root.right,targetSum-root.val);

        list1.removeLast();

    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<Integer>list1= new ArrayList<>();
        List<List<Integer>>list= new ArrayList<>();
        solve(list,list1,root,targetSum);
        return list;

    }
}
public class Tree_Med_113_Path_Sum_II {
    public static void main(String[] args) {

    }
}
