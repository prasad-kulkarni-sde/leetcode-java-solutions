package Tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution145 {
    public List<Integer> postorderTraversal(TreeNode root) {

        List<Integer>list= new ArrayList<>();
        TreeNode temp=root;
        Deque<TreeNode>deque=new ArrayDeque<>(),deque2= new ArrayDeque<>();
        deque.push(temp);
        while (!deque.isEmpty()){
           temp=deque.pop();
           deque2.push(temp);
           if (temp.left!=null)deque.push(temp.left);
           if (temp.right!=null)deque.push(temp.right);

        }
        while (!deque2.isEmpty()){
            list.add(deque2.pop().val);
        }


        return list;

    }
}
public class Tree_145_Binary_Tree_Postorder_Traversal {
    public static void main(String[] args) {

    }
}


/**  recursive approach
 *
 * public void solve(List<Integer> list, TreeNode temp){
 if(temp==null)return;

 solve(list,temp.left);
 solve(list,temp.right);
 list.add(temp.val);
 }
 public List<Integer> postorderTraversal(TreeNode root) {
 List<Integer>list= new ArrayList<>();
 TreeNode temp=root;
 solve(list,temp);
 return list;

 }
 }*/