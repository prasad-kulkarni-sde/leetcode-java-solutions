package Strings;

/*
* You are given a string allowed consisting of distinct characters and an array of strings words. A string is consistent if all characters in the string appear in the string allowed.

Return the number of consistent strings in the array words.
*
* Solved with the help of chatGPT*/
class Solution1684 {
    public int countConsistentStrings(String allowed, String[] words) {
        int count = 0;

        for (String word : words) {
            boolean isConsistent = true;

            for (int i = 0; i < word.length(); i++) {
                boolean found = false;

                for (int j = 0; j < allowed.length(); j++) {
                    if (word.charAt(i) == allowed.charAt(j)) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    isConsistent = false;
                    break;
                }
            }

            if (isConsistent) {
                count++;
            }
        }

        return count;
    }
}

public class Strings_1684_Count_the_Number_of_Consistent_Strings {
    public static void main(String[] args) {
        String allowed = "ab";
        String  []words = {"ad","bd","aaab","baa","badab"};
        Solution1684 sol= new Solution1684();
        int count= sol.countConsistentStrings(allowed,words);
        System.out.println(count);

    }
}
