package Two_D_Arrays;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution2610 {
    public List<List<Integer>> findMatrix(int[] nums) {
        List<List<Integer>>list1= new ArrayList<>();
        List<Integer>list3= new ArrayList<>();
        for (int num : nums) {
            list3.add(num);
        }
        System.out.println(list3);

        while(!list3.isEmpty()) {
            List<Integer>list= new ArrayList<>();
            Set<Integer> set= new HashSet<>();
            for(int j=0;j<list3.size();j++){
                if(!set.contains(list3.get(j))){
                    set.add(list3.get(j));
                    list.add(list3.get(j));
                }
            }
            for(int i:list) list3.remove(Integer.valueOf(i));
            list1.add(list);
        }
        return list1;

    }
}
public class Two_D_Med_2610_Convert_an_Array_Into_a_2D_Array_With_Conditions {
    public static void main(String[] args) {
        int[]nums = {1,3,4,1,2,3,1};
        System.out.println(new Solution2610().findMatrix(nums));

    }
}

/**class Solution {
 public List<List<Integer>> findMatrix(int[] nums) {
 int[] count = new int[nums.length + 1];

 List<List<Integer>> result = new ArrayList<>();
 for (int n : nums) {
 if (count[n] >= result.size()) {
 result.add(new ArrayList<>());
 }
 result.get(count[n]).add(n);
 count[n]++;
 }
 return result;
 }
 */