package Hashmap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// OMO

class Solution890 {
    public List<String> findAndReplacePattern(String[] words, String pattern) {

        List<String> list= new ArrayList<>();

        for(int i=0;i<words.length;i++){
            int limit=0;
            Map<Character,Character> map= new HashMap<>();
            for(int j=0;j<words[i].length();j++){
                char ch= words[i].charAt(j);
                char ch1= pattern.charAt(j);
                if(map.containsKey(ch)){
                    if(map.get(ch)!=ch1){
                        limit=1;
                        break;
                    }
                }
                else if(map.containsValue(ch1)){
                    limit=1;
                    break;
                }
                else map.put(ch,ch1);
            }
            if(limit==0) list.add(words[i]);
        }
        return list;

    }
}
public class HashMap_Med_890_Find_and_Replace_Pattern {
    public static void main(String[] args) {
        String []words = {"abc","deq","mee","aqq","dkd","ccc"};
        String pattern = "abb";
        System.out.println(new Solution890().findAndReplacePattern(words,pattern));

    }
}
