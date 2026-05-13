package Tree;

import java.util.HashMap;
import java.util.Map;

class Solution106 {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        Map<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<inorder.length;i++)map.put(inorder[i],i);

        return build(inorder,0,inorder.length-1,postorder,0,postorder.length-1,map);

    }
    public TreeNode build(int[] inorder,int is,int ie, int[] postorder, int ps,int pe, Map<Integer,Integer>map){

        if(is>ie || ps>pe)return null;

        TreeNode root= new TreeNode(postorder[pe]);

        int inRoot= map.get(postorder[pe]);
        int numsLeft= inRoot-is;

        root.left= build(inorder,is,inRoot-1,postorder,ps,ps+numsLeft-1,map);
        root.right= build(inorder,inRoot+1,ie,postorder,ps+numsLeft,pe-1,map);

        return root;

    }
}
public class Tree_Med_106_Construct_Binary_Tree_from_Inorder_and_Postorder_Traversal {
    public static void main(String[] args) {

    }
}
