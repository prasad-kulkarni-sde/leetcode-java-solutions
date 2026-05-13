/*
* Given an array of strings patterns and a string word, return the number of strings in patterns that exist as a substring in word.

A substring is a contiguous sequence of characters within a string.
*
* Solved using chatGpt*/

package Arrays;
class Solution1967 {
    public int numOfStrings(String[] patterns, String word) {
        int count=0;
        for (int i=0;i< patterns.length;i++) {
            boolean found = false;
            for (int j = 0; j < word.length()&& !found; j++) {
                for (int k = j; k < word.length(); k++) {
                    if (patterns[i].equals(word.substring(j, k+1))) {
                        count++;
                        found=true;
                        break;
                    }
                }
            }
        }
        return count;

    }
}
public class Array_Prob_1967_Number_of_Strings_That_Appear_as_Substrings_in_Word {
    public static void main(String[] args) {
        String[]patterns = {"a","b","c"};
        String word = "aaaaabbbbb";
        Solution1967 sol= new Solution1967();
        System.out.println(sol.numOfStrings(patterns,word));

    }

}

/*Simple solution was
*
* class Solution {
    public int numOfStrings(String[] patterns, String word) {
        int count = 0;
        for (String p : patterns){
           if (word.contains(p)){
             count ++;
            }
        }
        return count;
    }
}*/