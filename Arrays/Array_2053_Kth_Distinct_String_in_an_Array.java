package Arrays;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
/*A distinct string is a string that is present only once in an array.

Given an array of strings arr, and an integer k, return the kth distinct string present in arr. If there are fewer than k distinct strings, return an empty string "".

Note that the strings are considered in the order in which they appear in the array.

Did it on my own */

class Solution2053 {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map= new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
        }
        System.out.println(map);
        int m=0;
        for(var i: map.entrySet()){
            if (i.getValue() ==1){
                m++;
            }
            if(m==k){
                return i.getKey();
            }
        }
        return "";
    }
}
public class Array_2053_Kth_Distinct_String_in_an_Array {
    public static void main(String[] args) {
        String[]arr = {"d","b","c","b","c","a"};
        int k = 2;
        Solution2053 sol= new Solution2053();
        System.out.println(sol.kthDistinct(arr,k));


    }
}
