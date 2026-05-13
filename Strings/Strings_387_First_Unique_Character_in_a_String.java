package Strings;


import java.util.LinkedHashMap;
import java.util.Map;

class Solution387 {
    public int firstUniqChar(String s) {
        Map<Character,Integer> map= new LinkedHashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        String m="";
        for(var i: map.entrySet()){
            if(map.get(i.getKey())==1){ m= String.valueOf(i.getKey()); break;}
        }
        if(m.isEmpty()) return -1;
        return s.indexOf(m);
    }
}
public class Strings_387_First_Unique_Character_in_a_String {
    public static void main(String[] args) {
        String s = "aabb";
        System.out.println(new Solution387().firstUniqChar(s));

    }
}

/*better solution
*
*
* class Solution {
    public int firstUniqChar(String s) {
        int []freq= new int[26];
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            freq[ch-'a']++;
        }
        for(int i=0;i<s.length();i++){
            if(freq[s.charAt(i)-'a']==1) return s.indexOf(s.charAt(i));
        }
        return -1;

    }
}*/