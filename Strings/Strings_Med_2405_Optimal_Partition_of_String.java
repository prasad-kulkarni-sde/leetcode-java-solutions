package Strings;


class Solution2405 {
    public int partitionString(String s) {
        int count=0;
        StringBuilder a= new StringBuilder();
        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            if (String.valueOf(a).contains(String.valueOf(ch))) {
                count++;
                a = new StringBuilder();
            }
            a.append(ch);
        }
        if (String.valueOf(a).isEmpty()) return count;
        return count+1;


    }
}
public class Strings_Med_2405_Optimal_Partition_of_String {
    public static void main(String[] args) {
        String s = "abacaba";
        System.out.println(new Solution2405().partitionString(s));

    }
}


/*** Optimal Solution
 *
 * class Solution {
 *     public int partitionString(String s) {
 *         boolean[] seen = new boolean[26];
 *         int count = 1;
 *
 *         for (char ch : s.toCharArray()) {
 *             int idx = ch - 'a';
 *
 *             if (seen[idx]) {
 *
 *                 count++;
 *                 seen = new boolean[26];
 *             }
 *             seen[idx] = true;
 *         }
 *
 *         return count;
 *     }
 * }
 */
