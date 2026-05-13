/*
* Given two strings s and t, return true if t is an anagram of s, and false otherwise.
*
* Easier using array of characters
*
* Did use chatGpt and my own intuition*/

package Arrays;

import java.util.HashMap;
import java.util.Map;

class Solution242 {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        Map<Character,Integer> map1= new HashMap<>();

        for(int i=0;i<s.length();i++){
            if (map1.get(s.charAt(i))==null){
                map1.put(s.charAt(i),1);

            }
            else{
                map1.put(s.charAt(i),map1.get(s.charAt(i))+1);
            }
        }
        for (int i = 0; i < t.length(); i++) {
            if (map1.get(t.charAt(i))==null){
                map1.put(t.charAt(i),1);
            }
            else{
                map1.put(t.charAt(i),map1.get(t.charAt(i))-1);
            }
        }
        for(var i: map1.keySet()){
            if ((map1.get(i))!=0){
                return false;
            }
        }
        return true;
    }
}
public class Array_Prob_242_Valid_Anagram {
    public static void main(String[] args) {
        String s =  "rat", t = "car";
        Solution242 sol= new Solution242();
        System.out.println(sol.isAnagram(s,t));

    }
}

/* public boolean isAnagram(String s, String t) {


int[] count = new int[26];

        if(s.length()!=t.length())
        return false;

        for(int i=0;i<s.length();i++){
count[s.charAt(i) - 'a']++;
count[t.charAt(i) - 'a']--;
        }

      /*  for(int j=0;j<t.length();j++){
            count[t.charAt(j) - 'a']--;
        }

        for(int val : count){
        if(val!=0){
        return false;
        }
        }
        return true;
        }
        } */