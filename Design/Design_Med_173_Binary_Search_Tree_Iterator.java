package Design;
import Tree.TreeNode;

import java.util.ArrayList;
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
class BSTIterator {
    TreeNode temp;
    List<Integer> list= new ArrayList<>();
    public void solve(TreeNode root, List<Integer>list){
        if(root==null)return;
        solve(root.left,list);
        list.add(root.val);
        solve(root.right,list);

    }
    public BSTIterator(TreeNode root) {
        this.temp=root;
        solve(temp,list);

    }

    public int next() {

        return list.removeFirst();

    }

    public boolean hasNext() {


        return !list.isEmpty();

    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */
public class Design_Med_173_Binary_Search_Tree_Iterator {
    public static void main(String[] args) {

    }
}
