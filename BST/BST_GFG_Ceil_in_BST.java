package BST;

import Tree.TreeNode;

class Solution_GFG_01 {
    int findCeil(TreeNode root, int x) {

        int ceil=-1;
        while(root!=null){
            if(root.val==x)return x;
            else if(root.val<x)root=root.right;
            else{
                ceil=root.val;
                root=root.left;
            }
        }
        return ceil;

    }
}
public class BST_GFG_Ceil_in_BST {
    public static void main(String[] args) {

    }
    
}
