/*A sentence is a list of words that are separated by a single space with no leading or trailing spaces.

You are given an array of strings sentences, where each sentences[i] represents a single sentence.

Return the maximum number of words that appear in a single sentence.

I did it on my own */

package Strings;
class Solution2114 {
    public int mostWordsFound(String[] sentences) {
        int count=0;
        int res=-1;
        for(int i=0;i<sentences.length;i++){
            System.out.println("the value of res when i is "+i+ " is "+res);
            count=0;
            for(int j=0;j<sentences[i].length();j++){
                if((sentences[i].charAt(j))==(' ')){
                    count++;
                }
            }
            if(res<count){
                res=count;
            }
        }
        return res+1;
    }
}
public class Strings_2114_Maximum_Number_of_Words_Found_in_Sentences {
    public static void main(String[] args) {
      String[]s={"alice and bob love leetcode", "i think so too", "this is great thanks very much"};
      Solution2114 sol= new Solution2114();
        System.out.println(sol.mostWordsFound(s));
    }
}
