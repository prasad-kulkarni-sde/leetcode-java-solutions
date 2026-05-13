package BST;

import Tree.TreeNode;

import java.util.ArrayList;

class Solution_GFG_05 {
    TreeNode prev=null;
    TreeNode next=null;

    public ArrayList<TreeNode> findPreSuc(TreeNode root, int key) {
        TreeNode temp=root;
        while(temp!=null){
            if(key>=temp.val)temp=temp.right;
            else{
                next=temp;
                temp=temp.left;
            }
        }
        temp=root;
        while(temp!=null){
            if(key<=temp.val){

                temp=temp.left;
            }
            else{
                prev=temp;
                temp=temp.right;
            }
        }

        ArrayList<TreeNode> list= new ArrayList<>();
        list.add(prev);
        list.add(next);
        return list;
    }
}
public class BST_GFG_Predecessor_and_Successor {
    public static void main(String[] args) {
        
    }
}
