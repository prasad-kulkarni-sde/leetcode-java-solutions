package Tree;

import java.util.ArrayList;
import java.util.List;

class Solution257 {
    public boolean solve(List<String> list, TreeNode root, StringBuilder[] a){
        if (root==null){
            return false;
        }
        else if(root.left==null && root.right==null){
            a[0].append("->"+root.val);

            list.add(String.valueOf(a[0]));
            if(a[0].length()>3)a[0].delete(a[0].lastIndexOf("->"),a[0].length());

            return true;
        }



        if(a[0]==null)a[0]= new StringBuilder(""+root.val);
        else a[0].append("->"+root.val);



        solve(list,root.left,a);
        solve(list,root.right,a);


        if(a[0].length()>3)a[0].delete(a[0].lastIndexOf("->"),a[0].length());

        return false;
    }
    public List<String> binaryTreePaths(TreeNode root) {

        List<String>list= new ArrayList<>();
        StringBuilder[] a= new StringBuilder[1];
        if(root.left==null && root.right==null){
            list.add(""+root.val);
            return list;
        }
        solve(list,root,a);
        return list;

    }
}
public class Tree_257_Binary_Tree_Paths {
    public static void main(String[] args) {

    }
}

/**class Solution {
 public List<String> binaryTreePaths(TreeNode root) {
 List<String> result = new ArrayList<>();
 if (root == null) return result;

 TreePaths(root, new StringBuilder(), result);
 return result;
 }

 void TreePaths(TreeNode root, StringBuilder path, List<String> result) {
 int len = path.length();

 path.append(root.val);

 if (root.left == null && root.right == null) {
 result.add(path.toString());
 } else {
 path.append("->");
 if (root.left != null) TreePaths(root.left, path, result);
 if (root.right != null) TreePaths(root.right, path, result);
 }

 path.setLength(len);
 }
 }*/