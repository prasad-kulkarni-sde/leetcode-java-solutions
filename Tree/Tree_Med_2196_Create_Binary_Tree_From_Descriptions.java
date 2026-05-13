package Tree;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class Solution2196 {
    public TreeNode createBinaryTree(int[][] nums) {
        Map<Integer,TreeNode> map= new HashMap<>();
        Set<Integer> set= new HashSet<>();

        for(int i=0;i<nums.length;i++){

            set.add(nums[i][1]);
            if(!map.containsKey(nums[i][0])){
                map.put(nums[i][0], new TreeNode(nums[i][0]));
            }
            if(!map.containsKey(nums[i][1])) map.put(nums[i][1], new TreeNode(nums[i][1]));

            if(nums[i][2]==1)map.get(nums[i][0]).left= map.get(nums[i][1]);
            else map.get(nums[i][0]).right= map.get(nums[i][1]);
        }

        for(var i:map.entrySet())if(!set.contains(i.getKey()))return map.get(i.getKey());

        return null;

    }
}
public class Tree_Med_2196_Create_Binary_Tree_From_Descriptions {
    public static void main(String[] args) {

    }
}
