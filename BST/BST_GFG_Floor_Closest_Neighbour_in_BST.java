package BST;

import Tree.TreeNode;

class Solution {
    public int findMaxFork(TreeNode root, int x) {
        int floor=-1;
        while(root!=null){
            if(root.val==x)return x;
            else if(root.val>x)root=root.left;
            else{
                floor=root.val;
                root=root.right;
            }
        }
        return floor;
    }
}
public class BST_GFG_Floor_Closest_Neighbour_in_BST {
    public static void main(String[] args) {

    }
}
