/*You have n boxes. You are given a binary string boxes of length n, where boxes[i] is '0' if the ith box is empty, and '1' if it contains one ball.

In one operation, you can move one ball from a box to an adjacent box. Box i is adjacent to box j if abs(i - j) == 1. Note that after doing so, there may be more than one ball in some boxes.

Return an array answer of size n, where answer[i] is the minimum number of operations needed to move all the balls to the ith box.

Each answer[i] is calculated considering the initial state of the boxes.

I solved it mostly on my own, little correction from chatGPT was there...*/

package Strings;
class Solution1769 {
    public int[] minOperations(String boxes) {
        int []ans= new int[boxes.length()];
        for(int i=0; i<boxes.length();i++){
            for(int j=0; j<boxes.length();j++){
                if(boxes.charAt(j)=='1'){
                    ans[i]+= Math.abs(i-j);
                }
            }
        }
        return ans;
    }
}
public class Strings_Med_1769_Minimum_Number_of_Operations_to_Move_All_Balls_to_Each_Box {
    public static void main(String[] args) {
        String boxes = "110";
        Solution1769 sol= new Solution1769();
        int []ans= sol.minOperations(boxes);
        for(int i: ans){
            System.out.print(i+ " ");
        }

    }
}
