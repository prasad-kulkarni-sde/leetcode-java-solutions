package Tree;

import com.sun.source.tree.Tree;

import java.util.*;


class Solution652 {
    public void solve(TreeNode root, Map<Integer,TreeNode> map){
        if(root==null)return;
        if(!map.containsKey(root.val))map.put(root.val,null);
        else map.put(root.val, root);
        solve(root.left,map);
        solve(root.right,map);
    }
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        Map<Integer,TreeNode> map= new HashMap<>();
        solve(root,map);
        List<TreeNode>list= new ArrayList<>();
        for(var i:map.entrySet())if(i.getValue()!=null)list.add(i.getValue());
        return list;

    }
}
public class Tree_Med_652_Find_Duplicate_Subtrees {
    public static void main(String[] args) {

    }
}
