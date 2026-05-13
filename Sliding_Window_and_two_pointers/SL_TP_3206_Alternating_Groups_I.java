package Sliding_Window_and_two_pointers;
/*did it on my own
*
* There is a circle of red and blue tiles. You are given an array of integers colors. The color of tile i is represented by colors[i]:

colors[i] == 0 means that tile i is red.
colors[i] == 1 means that tile i is blue.
Every 3 contiguous tiles in the circle with alternating colors (the middle tile has a different color from its left and right tiles) is called an alternating group.

Return the number of alternating groups.

Note that since colors represents a circle, the first and the last tiles are considered to be next to each other.
* */
class Solution3206 {
    public int numberOfAlternatingGroups(int[] colors) {
        int count=0,n=colors.length-1;
        if(colors[0]!=colors[colors.length-1]&&colors[0]!=colors[1]) count++;
        if(colors[n]!= colors[0] && colors[n]!=colors[n-1]) count++;
        for(int i=1;i<n;i++){
            if(colors[i]!=colors[i-1]&&colors[i]!=colors[i+1]) count++;
        }
        return count;

    }
}
public class SL_TP_3206_Alternating_Groups_I {
    public static void main(String[] args) {
        int[]colors = {0,1,0,0,1};
        System.out.println(new Solution3206().numberOfAlternatingGroups(colors));

    }
}
