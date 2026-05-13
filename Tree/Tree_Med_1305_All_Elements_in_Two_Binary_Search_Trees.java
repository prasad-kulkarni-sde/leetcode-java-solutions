package Tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution1305 {
    public void solve(TreeNode root, List<Integer> list){
        if(root==null)return;

        solve(root.left,list);
        list.add(root.val);
        solve(root.right,list);
    }
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        List<Integer>list= new ArrayList<>();
        List<Integer>list1= new ArrayList<>();

        solve(root1,list);
        solve(root2,list);
        Collections.sort(list);
        return list;

    }
}
public class Tree_Med_1305_All_Elements_in_Two_Binary_Search_Trees {
    public static void main(String[] args) {

    }
}
