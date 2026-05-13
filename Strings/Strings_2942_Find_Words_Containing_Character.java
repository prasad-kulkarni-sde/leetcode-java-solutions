/*You are given a 0-indexed array of strings words and a character x.

Return an array of indices representing the words that contain the character x.

Note that the returned array may be in any order.

I did it on my own */

package Strings;

import java.util.ArrayList;
import java.util.List;

class Solution2942 {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> result= new ArrayList<>();
        for(int i=0;i <words.length;i++){
            for(int j=0; j<words[i].length();j++){
                if(words[i].charAt(j)==x){
                    result.add(i);
                    break;
                }
            }
        }
        return result;
    }
}
public class Strings_2942_Find_Words_Containing_Character {
    public static void main(String[] args) {
         String[]words = {"leet","code"};
         char x= 'e';
         Solution2942 sol= new Solution2942();
         List<Integer> new_list= sol.findWordsContaining(words,x);
        System.out.println(new_list);
    }
}
