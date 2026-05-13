package Hashmap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution2780 {
    public int minimumIndex(List<Integer> nums) {
        int n = nums.size();

        int candidate = 0, vote = 0;          //[2,1,3,1,1,1,7,1,2,1]
        for (int num : nums) {
            if (vote == 0) {
                candidate = num;
                vote = 1;
            } else if (num == candidate) {
                vote++;
            } else {
                vote--;
            }
        }

        int totalFreq = 0;
        for (int num : nums) {
            if (num == candidate) totalFreq++;
        }

        int leftFreq = 0;
        for (int i = 0; i < n; i++) {
            if (nums.get(i) == candidate) leftFreq++;


            if (leftFreq * 2 > (i + 1) &&
                    (totalFreq - leftFreq) * 2 > (n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}

public class HashMap_Med_2780_Minimum_Index_of_a_Valid_Split {
    public static void main(String[] args) {
        List<Integer> list= new ArrayList<>();
        list.add(3);
        list.add(3);
        list.add(3);
        list.add(3);
        list.add(7);
        list.add(2);
        list.add(2);
        System.out.println(new Solution2780().minimumIndex(list));

    }
}

/**

 class Solution2780 {
 public int minimumIndex(List<Integer> nums) {
 Map<Integer,Integer> map= new HashMap<>();
 for(int i:nums){
 map.put(i,map.getOrDefault(i,0)+1);
 }
 System.out.println(map);
 int max=0;
 int key=0;
 for(var i: map.entrySet()){
 if(i.getValue()>max){
 max= i.getValue();
 key= i.getKey();
 }
 }
 System.out.println("max value is "+max+" and key is "+key);
 int count=0,partition=-1;
 for(int i=0;i<nums.size();i++){ /// [2,1,3,1,1,1,7,1,2,1]
 if(nums.get(i)==key)count++;
 System.out.println("at iteration "+i+" count is "+count);
 if(count > ((i+1)/2) && ((max-count)> ((nums.size())-(i+1))/2)){
 partition=i;
 break;
 }
 }
 return partition;

 }
 }*/