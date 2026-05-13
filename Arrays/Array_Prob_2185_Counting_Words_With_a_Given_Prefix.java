/*You are given an array of strings words and a string pref.

 Return the number of strings in words that contain pref as a prefix.

 A prefix of a string s is any leading contiguous substring of s.

 did it on my own, though could've been better*/

package Arrays;
class Solution2185 {
    public int prefixCount(String[] words, String pref) {
        int count=0;
        for (String i :words) {
            if (i.startsWith(pref))count++;

        }
        return count;
    }
}
public class Array_Prob_2185_Counting_Words_With_a_Given_Prefix {
    public static void main(String[] args) {
      String[]words = {"pay","attention","practice","attend"};
      String  pref = "at";
      Solution2185 sol= new Solution2185();
        System.out.println(sol.prefixCount(words,pref));
    }
}


/* My first approach, totally bad

class Solution2185 {
    public int prefixCount(String[] words, String pref) {
        int count=0;
        for (int i = 0; i < words.length; i++) {
            int sum=0;
            for (int j = 0; j < pref.length(); j++) {
                if (words[i].charAt(j)==(pref.charAt(j)) && words[i].length()>=pref.length()){
                    sum++;
                }
                if (sum== pref.length()-1){
                    count++;
                }
            }

        }
        return count;
    }
}*/