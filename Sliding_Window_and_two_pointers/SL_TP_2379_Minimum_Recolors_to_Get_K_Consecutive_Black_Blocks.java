package Sliding_Window_and_two_pointers;
/* did it on my own
*
* You are given a 0-indexed string blocks of length n, where blocks[i] is either 'W' or 'B', representing the color of the ith block. The characters 'W' and 'B' denote the colors white and black, respectively.

You are also given an integer k, which is the desired number of consecutive black blocks.

In one operation, you can recolor a white block such that it becomes a black block.

Return the minimum number of operations needed such that there is at least one occurrence of k consecutive black blocks.

 */
class Solution2379 {
    public int minimumRecolors(String blocks, int k) {
        int count=0,l=0,r=0,min=100;
        while(r<blocks.length()){
            if(blocks.charAt(r)=='W') count++;
            while((r-l+1)>k){
                if(blocks.charAt(l)=='W')count--;
                l++;
            }

            if((r-l+1)==k && count>0) min= Math.min(min,count);
            r++;
        }
        return min;

    }
}
public class SL_TP_2379_Minimum_Recolors_to_Get_K_Consecutive_Black_Blocks {
    public static void main(String[] args) {
        String blocks= "WBWW";
        int k=2;
        System.out.println(new Solution2379().minimumRecolors(blocks,k));


    }
}
