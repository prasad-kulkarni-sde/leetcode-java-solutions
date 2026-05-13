/*You are given a string s and an integer array indices of the same length. The string s will be shuffled such that the character at the ith position moves to indices[i] in the shuffled string.

Return the shuffled string.

I did it on my own */

package Arrays;

import java.util.TreeMap;

class Solution1528 {
    public String restoreString(String s, int[] indices) {
        TreeMap<Integer,String> new_hash= new TreeMap<>();
        for(int i=0; i<indices.length;i++){
            new_hash.put(indices[i], String.valueOf(s.charAt(i)));
        }
        String a="";
        for(String i: new_hash.values()){
            a+= i;
        }
        return a;
    }
}
public class Array_Prob_1528_Shuffle_String {
    public static void main(String[] args) {
        String  s = "codeleet";
        int[] indices = {4,5,6,7,0,2,1,3};
        Solution1528 sol= new Solution1528();
        System.out.println(sol.restoreString(s,indices));
    }
}
/*Better solution
*
* class Solution {
    public String restoreString(String s, int[] indices) {
       char[] a= new char[s.length()];
       for(int i=0;i<indices.length;i++){
        a[indices[i]]=s.charAt(i);
       }
       return new String (a);
    }
}*/