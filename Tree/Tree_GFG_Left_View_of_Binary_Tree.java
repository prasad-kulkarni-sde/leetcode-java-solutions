package Tree;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

class Solution_GFG_03 {
    public void solve(TreeNode root, ArrayList<Integer> list, Map<Integer,Integer> map, int min){
        if(root==null)return;

        if(!map.containsKey(min)){
            map.put(min,root.val);
            list.add(root.val);
        }

        solve(root.left,list,map,min+1);
        solve(root.right,list,map,min+1);
    }

    public ArrayList<Integer> leftView(TreeNode root) {
        // code here
        ArrayList<Integer>list= new ArrayList<>();
        Map<Integer,Integer>map= new HashMap<>();

        solve(root,list,map,0);

        return list;
    }
}
public class Tree_GFG_Left_View_of_Binary_Tree {
    public static void main(String[] args) {
        
    }
}
