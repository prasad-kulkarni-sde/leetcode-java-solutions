package Strings;

import java.util.HashMap;
import java.util.Map;
/*Given two strings ransomNote and magazine, return true if ransomNote can be constructed by using the letters from magazine and false otherwise.

Each letter in magazine can only be used once in ransomNote.

OMO*/
class Solution383 {
    public boolean canConstruct(String ransomNote, String magazine) {
         Map<Character,Integer> map= new HashMap<>();
         for(int i=0;i<magazine.length();i++){
             char ch= magazine.charAt(i);
             map.put(ch,map.getOrDefault(ch,0)+1);
         }
        for (int i = 0; i < ransomNote.length(); i++) {
            char ch= ransomNote.charAt(i);
            if (map.containsKey(ch)){
                map.put(ch,map.get(ch)-1);
                if (map.get(ch)==0) map.remove(ch);
            }
            else return false;
        }
        return true;
    }
}
public class Strings_383_Ransom_Note {
    public static void main(String[] args) {
         String ransomNote = "a", magazine = "b";
        System.out.println(new Solution383().canConstruct(ransomNote,magazine));
    }
}
