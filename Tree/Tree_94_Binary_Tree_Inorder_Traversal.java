package Tree;

import java.util.*;

class Solution94 {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list= new ArrayList<>();
        Deque<TreeNode> deque= new ArrayDeque<>();
        TreeNode temp= root;
        if (temp==null)return list;

        while (true){
            if (temp!=null){
                deque.push(temp);
                temp=temp.left;
            }
            else{
                if(!deque.isEmpty())break;
                temp=deque.pop();
                list.add(temp.val);
                temp=temp.right;
            }
        }

        return list;


    }

}
public class Tree_94_Binary_Tree_Inorder_Traversal {
    public static void main(String[] args) {

    }
}

/**    // recursive method
 public void solve(TreeNode root, List<Integer>list){
 if(root==null)return;

 solve(root.left,list);
 list.add(root.val);
 solve(root.right,list);

 }
 public List<Integer> inorderTraversal(TreeNode root) {
 List<Integer> list= new ArrayList<>();
 TreeNode temp= root;
 solve(temp,list);
 return list;


 }*/

/***Morris Traversal
 *
 * class Solution{
 *     public List<Integer> inorderTraversal(TreeNode root) {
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
 *                     temp=temp.left;
 *                 }
 *                 else{
 *                     prev.right=null;
 *                     list.add(temp.val);
 *                     temp=temp.right;
 *                 }
 *             }
 *         }
 *         return list;
 *
 *     }
 * }*/