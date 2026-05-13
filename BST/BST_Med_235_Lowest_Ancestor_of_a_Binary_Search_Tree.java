package BST;

import Tree.TreeNode;

import java.util.ArrayList;
import java.util.List;

class Solution235 {
    public void solve(TreeNode root,int target,List<TreeNode>list){
        if(root==null || (!list.isEmpty() && list.getLast().val==target))return;

        list.add(root);
        if (target<root.val)solve(root.left,target,list);
        else solve(root.right,target,list);

        if(list.getLast().val!=target)list.removeLast();
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        List<TreeNode> list= new ArrayList<>();
        List<TreeNode>list1= new ArrayList<>();
        solve(root,p.val,list);
        solve(root,q.val,list1);
        int m= Math.min(list.size(), list1.size());
        TreeNode ans=null;

        for(int i=0;i<m;i++){
            if (list.get(i)==(list1.get(i)))ans= list1.get(i);
        }
        return ans;


    }
}
public class BST_Med_235_Lowest_Ancestor_of_a_Binary_Search_Tree {
    public static void main(String[] args) {

    }
}
