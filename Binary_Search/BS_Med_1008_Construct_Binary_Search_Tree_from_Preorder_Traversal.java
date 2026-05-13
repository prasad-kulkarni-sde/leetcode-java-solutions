package Binary_Search;

import Tree.TreeNode;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

class Solution1008 {
    public TreeNode build(int[]preorder,int preStart,int preEnd,int[]inorder,int inStart,int inEnd,Map<Integer,Integer>map){

        if(preStart>preEnd || inStart>inEnd)return null;

        TreeNode root= new TreeNode(preorder[preStart]);

        int inRoot= map.get(root.val);
        int numsLeft= inRoot-inStart;

        root.left= build(preorder,preStart+1,preStart+numsLeft,inorder,inStart,inRoot-1,map);
        root.right=build(preorder,preStart+numsLeft+1,preEnd,inorder,inRoot+1,inEnd,map);

        return root;
    }
    public TreeNode bstFromPreorder(int[] preorder) {
        int[]inorder= preorder.clone();
        Arrays.sort(preorder);
        Map<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<preorder.length;i++){
            map.put(preorder[i],i);
        }
        return build(inorder,0,inorder.length-1,preorder,0,preorder.length-1,map);


    }
}
public class BS_Med_1008_Construct_Binary_Search_Tree_from_Preorder_Traversal {
    public static void main(String[] args) {

    }
}


//better soln --
//
// class Solution {
//    private int idx = 0;
//
//    private TreeNode build(int[] preorder, int maxVal) {
//        if (idx == preorder.length || preorder[idx] > maxVal)
//            return null;
//
//        TreeNode root = new TreeNode(preorder[idx++]);
//        root.left = build(preorder, root.val);
//        root.right = build(preorder, maxVal);
//
//        return root;
//    }
//
//    public TreeNode bstFromPreorder(int[] preorder) {
//        return build(preorder, Integer.MAX_VALUE);
//    }
//}