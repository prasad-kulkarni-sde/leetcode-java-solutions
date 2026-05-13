package Hashmap;

import java.util.*;

class Solution3527 {
    public String findCommonResponse(List<List<String>> responses) {
        Map<String,Integer> map= new TreeMap<>();
        for (List<String> response : responses) {
            Set<String> set = new HashSet<>(response);
            for (var m : set) {
                map.put(m, map.getOrDefault(m, 0) + 1);
            }
        }
        int max=0;
        for(var i: map.entrySet()) max= Math.max(max,i.getValue());
        for (var i: map.entrySet()) {
            if (max==i.getValue()) return i.getKey();
        }
        return "";



    }
}
public class HashMap_Med_3527_Find_the_Most_Common_Response {
    public static void main(String[] args) {
        List<List<String>> list= new ArrayList<>();
        List<String>list1= new ArrayList<>();
        list1.add("good");
        list1.add("ok");
        list1.add("good");

        List<String>list2= new ArrayList<>();

        list2.add("ok");
        list2.add("bad");

        List<String>list3= new ArrayList<>();
        list3.add("bad");
        list3.add("notsure");


        List<String>list4= new ArrayList<>();
        list4.add("good");
        list4.add("great");

        list.add(list1);
        list.add(list2);
        list.add(list3);
        list.add(list4);

        System.out.println(new Solution3527().findCommonResponse(list));


    }
}

/** Optimal code
 *
 * class Solution {
 *     public String findCommonResponse(List<List<String>> responses) {
 *
 *         Map<String, Integer> freq = new HashMap<>();
 *
 *         for (List<String> resp : responses) {
 *             Set<String> set = new HashSet<>(resp);
 *             for (String r : set) {
 *                 freq.put(r, freq.getOrDefault(r, 0) + 1);
 *             }
 *         }
 *
 *         int max = 0;
 *         String ans = "";
 *
 *         for (var entry : freq.entrySet()) {
 *             String key = entry.getKey();
 *             int count = entry.getValue();
 *
 *             if (count > max) {
 *                 max = count;
 *                 ans = key;
 *             } else if (count == max && key.compareTo(ans) < 0) {
 *                 ans = key;
 *             }
 *         }
 *
 *         return ans;
 *     }
 * }*/