package Tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

class Solution637 {
    public void solve(TreeNode root, Map<Integer,double[]> map, int min){
        if(root==null)return;

        map.putIfAbsent(min, new double[2]);

        double[] arr = map.get(min);
        arr[0] += 1.0;
        arr[1] += root.val;

        solve(root.left,map,min+1);
        solve(root.right,map,min+1);

    }
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> list= new ArrayList<>();
        Map<Integer,double[]> map= new TreeMap<>();
        solve(root,map,0);

        for(var i: map.entrySet()){
            list.add(i.getKey(),i.getValue()[1]/i.getValue()[0]);
        }
        return list;


    }
}
public class Tree_637_Average_of_Levels_in_Binary_Tree {
    public static void main(String[] args) {

    }
}
