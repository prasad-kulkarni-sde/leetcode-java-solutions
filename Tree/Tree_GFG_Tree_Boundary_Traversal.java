package Tree;

import java.util.ArrayList;

class Solution_GFG_01 {
    public boolean isLeaf(TreeNode root){
        return root.left==null && root.right==null;
    }

    void addLeft(TreeNode root, ArrayList<Integer> list){
        TreeNode cur=root.left;
        while(cur!=null){
            if(!isLeaf(cur)) list.add(cur.val);
            if(cur.left!=null)cur=cur.left;
            else cur=cur.right;
        }
    }

    void addRight(TreeNode root,ArrayList<Integer>list){
        TreeNode cur=root.right;
        ArrayList<Integer>list1= new ArrayList<>();
        while(cur!=null){
            if(!isLeaf(cur)) list1.add(cur.val);
            if(cur.right!=null)cur=cur.right;
            else cur=cur.left;
        }
        for(int i=list1.size()-1;i>=0;--i){
            list.add(list1.get(i));
        }
    }

    void addLeaves(TreeNode root,ArrayList<Integer>list){
        if(isLeaf(root)){
            list.add(root.val);
            return;
        }
        if(root.left!=null)addLeaves(root.left,list);
        if(root.right!=null)addLeaves(root.right,list);
    }
    ArrayList<Integer> boundaryTraversal(TreeNode root) {
        ArrayList<Integer>list= new ArrayList<>();
        if(!isLeaf(root))list.add(root.val);
        addLeft(root,list);
        addLeaves(root,list);
        addRight(root,list);
        return list;
    }
}
public class Tree_GFG_Tree_Boundary_Traversal {
    public static void main(String[] args) {
        
    }
}
