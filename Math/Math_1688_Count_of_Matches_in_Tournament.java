package Math;
/*You are given an integer n, the number of teams in a tournament that has strange rules:

If the current number of teams is even, each team gets paired with another team. A total of n / 2 matches are played, and n / 2 teams advance to the next round.
If the current number of teams is odd, one team randomly advances in the tournament, and the rest gets paired. A total of (n - 1) / 2 matches are played, and (n - 1) / 2 + 1 teams advance to the next round.
Return the number of matches played in the tournament until a winner is decided.

On my Own*/

class Solution1688 {
    public int numberOfMatches(int n) {
        return n-1;
    }
}
public class Math_1688_Count_of_Matches_in_Tournament {
    public static void main(String[] args) {
        int n=7;
        Solution1688 sol= new Solution1688();
        System.out.println(sol.numberOfMatches(n));

    }
}
