package Tree;
class Solution101 {
    public boolean isSymmetric(TreeNode root) {
        if (root == null) return true;


        return check(root.left, root.right);



    }

    public boolean check(TreeNode left, TreeNode right) {
        if (left == null && right == null) {
            return true;
        }
        if (left == null || right == null) {
            return false;
        }

        if (left.val != right.val) return false;
        return check(left.right, right.left) && check (left.left, right.right);


    }
}
public class Tree_101_Symmetric_Tree {
    public static void main(String[] args) {

    }
}

/**
 * class Solution {
 *
 *     public void solveLeft(TreeNode root,List<Integer>list){
 *         if(root==null){
 *             list.add(null);
 *             return;
 *         }
 *         list.add(root.val);
 *
 *         solveLeft(root.left,list);
 *         solveLeft(root.right,list);
 *     }
 *     public void solveRight(TreeNode root,List<Integer>list){
 *         if(root==null){
 *             list.add(null);
 *             return;
 *         }
 *
 *         list.add(root.val);
 *
 *
 *         solveRight(root.right,list);
 *         solveRight(root.left,list);
 *     }
 *     public boolean isSymmetric(TreeNode root) {
 *
 *
 *         List<Integer>list= new ArrayList<>();
 *         List<Integer>list1= new ArrayList<>();
 *
 *         solveLeft(root.left,list);
 *         solveRight(root.right,list1);
 *
 *
 *         return list.equals(list1);
 *
 *     }
 * }*/
