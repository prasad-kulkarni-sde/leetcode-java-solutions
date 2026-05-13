package Hashmap;

import java.util.*;

class Solution451 {
    public String frequencySort(String s) {
        Map<Character,Integer> map= new HashMap<>();
        for(int i=0;i< s.length();i++){
            char ch= s.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        List<Map.Entry<Character, Integer>> list = new ArrayList<>(map.entrySet());

        list.sort(Map.Entry.<Character, Integer>comparingByValue().reversed());

        StringBuilder a=new StringBuilder();
        for (Map.Entry<Character, Integer> characterIntegerEntry : list) {
            a.append(String.valueOf(characterIntegerEntry.getKey()).repeat(Math.max(0, characterIntegerEntry.getValue())));
        }
        return String.valueOf(a);


    }
}
public class HashMap_Med_451_Sort_Characters_By_Frequency {
    public static void main(String[] args) {
        System.out.println(new Solution451().frequencySort("tree"));

    }
}
