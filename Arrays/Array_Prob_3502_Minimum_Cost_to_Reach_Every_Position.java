package Arrays;/*You are given an integer array cost of size n. You are currently at position n (at the end of the line) in a line of n + 1 people (numbered from 0 to n).

You wish to move forward in the line, but each person in front of you charges a specific amount to swap places. The cost to swap with person i is given by cost[i].

You are allowed to swap places with people as follows:

If they are in front of you, you must pay them cost[i] to swap with them.
If they are behind you, they can swap with you for free.
Return an array answer of size n, where answer[i] is the minimum total cost to reach each position i in the line.

I did it on my own*/

class Solution3502 {
    public int[] minCosts(int[] cost) {
        int smaller=cost[0];
        int index=0;
        int [] answer= new int[cost.length];
        for(int i:cost){
            if(i<=smaller){
                smaller=i;
            }
            answer[index++]=smaller;
        }
        return answer;
    }
}

public class Array_Prob_3502_Minimum_Cost_to_Reach_Every_Position {
    public static void main(String[] args) {
        int[]cost = {5,3,4,1,3,2};
        Solution3502 sol= new Solution3502();
        int[]arr2= sol.minCosts(cost);
        for(int i :arr2){
            System.out.print(i+ " ");
        }
    }
}
