package Tree;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import Tree.TreeNode.*;

class Solution144 {
    //iterative method
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer>list= new ArrayList<>();
        TreeNode temp=root;
        if(temp==null)return list;
        Deque<TreeNode>deque= new ArrayDeque<>();
        deque.push(temp);
        while (!deque.isEmpty()){
            temp=deque.pop();
            list.add(temp.val);

            if (temp.right!=null)deque.push(temp.right);
            if (temp.left!=null) deque.push(temp.left);

        }
        return list;

    }
}

public class Tree_144_Binary_Tree_Preorder_Traversal {
    public static void main(String[] args) {

    }
}

//class Solution144 {
//
//    //recursive traversal
//    public void solve(TreeNode root, List<Integer> list){
//        if(root==null)return;
//
//        list.add(root.val);
//        solve(root.left,list);
//        solve(root.right,list);
//    }
//    public List<Integer> preorderTraversal(TreeNode root) {
//        List<Integer>list= new ArrayList<>();
//        TreeNode temp=root;
//        solve(temp,list);
//        return list;
//
//    }
//}


/***Preorder traversal
 *
 * class Solution{
 *     public List<Integer> preorderTraversal(TreeNode root) {
 *         List<Integer> list= new ArrayList<>();
 *         TreeNode temp=root;
 *         while(temp!=null){
 *             if(temp.left==null){
 *                 list.add(temp.val);
 *                 temp=temp.right;
 *             }
 *             else{
 *                 TreeNode prev=temp.left;
 *                 while(prev.right!=null && prev.right!=temp)prev=prev.right;
 *                 if(prev.right==null){
 *                     prev.right=temp;
 *                     list.add(temp.val);
 *                     temp=temp.left;
 *                 }
 *                 else{
 *                     prev.right=null;
 *
 *                     temp=temp.right;
 *                 }
 *             }
 *         }
 *         return list;
 *
 *     }
 * }*/