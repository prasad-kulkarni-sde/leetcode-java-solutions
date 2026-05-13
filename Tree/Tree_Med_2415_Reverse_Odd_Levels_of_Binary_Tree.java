package Tree;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution2415 {
    public void solve(Map<Integer,List<Integer>>map, TreeNode root,int min){
        if(root==null)return;
        if(min%2==1){
            if (!map.containsKey(min)) {
                map.put(min, new ArrayList<>());
            }
            map.get(min).add(root.val);
        }

        solve(map,root.left,min+1);
        solve(map,root.right,min+1);

    }
    public void create(Map<Integer,List<Integer>>map,TreeNode root,int min){
        if(root==null)return;

        if(map.containsKey(min)){
            root.val=map.get(min).removeLast();
        }

        create(map,root.left,min+1);
        create(map,root.right,min+1);

    }
    public TreeNode reverseOddLevels(TreeNode root) {
        Map<Integer,List<Integer>>map= new HashMap<>();
        solve(map,root,0);

        create(map,root,0);
        return root;

    }
}
public class Tree_Med_2415_Reverse_Odd_Levels_of_Binary_Tree {
    public static void main(String[] args) {

    }
}
