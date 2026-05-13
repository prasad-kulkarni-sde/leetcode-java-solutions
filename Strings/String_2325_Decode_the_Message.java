package Strings;

import java.util.HashMap;
import java.util.Map;

class Solution2325 {
    public String decodeMessage(String key, String message) {
        Map<Character, Character> map= new HashMap<>();
        int index=0;
        for(int i=0;i<key.length();i++){
            char ch= key.charAt(i);
            if (!map.containsKey(ch) && ch!=' ') map.put(ch, (char) ('a'+ index++));
        }
        String answer="";
        for (int i = 0; i < message.length(); i++) {
            char ch= message.charAt(i);
            if (ch!= ' ') answer+=map.get(ch);
            else answer+=ch;
        }
        return answer;

    }
}
public class String_2325_Decode_the_Message {
    public static void main(String[] args) {
          String key = "the quick brown fox jumps over the lazy dog", message = "vkbs bs t suepuv";
        System.out.println(new Solution2325().decodeMessage(key,message));
    }
}
