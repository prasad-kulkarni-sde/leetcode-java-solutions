package Hashmap;

import java.util.HashMap;
import java.util.Map;

class Solution3223 {
    public int minimumLength(String s) {
        Map<Character,Integer> map= new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int count=0;
        for(var i: map.entrySet()){

            if(i.getValue()<=2) count+=i.getValue();
            else if(i.getValue()%2==0) count+=2;
            else count++;
        }
        return count;

    }
}
public class HashMap_Med_3223_Minimum_Length_of_String_After_Operations {
    public static void main(String[] args) {
         String  s = "abaacbcbb";
        System.out.println(new Solution3223().minimumLength(s));
    }
}
