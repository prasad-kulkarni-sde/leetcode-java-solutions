package Strings;

/*A sentence is a list of words that are separated by a single space with no leading or trailing spaces. Each of the words consists of
  only uppercase and lowercase English letters (no punctuation).

For example, "Hello World", "HELLO", and "hello world hello world" are all sentences.
You are given a sentence s and an integer k. You want to truncate s such that it contains only the first k words. Return s after truncating
 it.

 I did it on my own */

class Solution1816 {
    public String truncateSentence(String s, int k) {
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==' '){
                count++;
            }

            if (count==k){
                return s.substring(0,i);
            }
        }
        return s;
    }
}
public class Strings_1816_Truncate_Sentence {
    public static void main(String[] args) {
        String  s = "Hello how are you Contestant";
        int k = 4;
        Solution1816 sol= new Solution1816();
        System.out.println(sol.truncateSentence(s,k));

    }
}
