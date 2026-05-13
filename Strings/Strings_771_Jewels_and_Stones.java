/*You're given strings jewels representing the types of stones that are jewels, and stones representing the stones you have. Each character
in stones is a type of stone you have. You want to know how many of the stones you have are also jewels.

Letters are case-sensitive, so "a" is considered a different type of stone from "A".

I did it on my own*/

package Strings;

class Solution771 {
    public int numJewelsInStones(String jewels, String stones) {
        int count=0;
        for(int i=0;i<jewels.length();i++){
            for(int j=0;j<stones.length();j++){
                if(stones.charAt(j)==jewels.charAt(i)){
                    count++;
                }
            }
        }
        return count;

    }
}
public class Strings_771_Jewels_and_Stones {
    public static void main(String[] args) {
        String jewels = "aA", stones = "aAAbbbb";
        Solution771 sol= new Solution771();
        System.out.println(sol.numJewelsInStones(jewels,stones));
    }
}
