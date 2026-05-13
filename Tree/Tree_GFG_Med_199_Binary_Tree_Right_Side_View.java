package Tree;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution199 {
    public void solve(TreeNode root, List<Integer> list, Map<Integer,Integer>map, int min){
        if(root==null)return;

        if(!map.containsKey(min)){
            map.put(min,root.val);
            list.add(root.val);
        }

        solve(root.right,list,map,min+1);
        solve(root.left,list,map,min+1);




    }
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer>list= new ArrayList<>();
        Map<Integer,Integer> map= new HashMap<>();
        solve(root,list,map,0);

        return list;


    }
}
public class Tree_GFG_Med_199_Binary_Tree_Right_Side_View {
    public static void main(String[] args) {

    }
}
