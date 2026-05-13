package Recursion;
class Solution3304 {
    public char kthCharacter(int k) {
        return (char)('a' + solve(k));
    }

    private int solve(int k) {
        if (k == 1) return 0;

        int length = 1;
        while (length < k) length *= 2;

        int half = length / 2;
        return 1 + solve(k - half);
    }
}
public class Recursion_3304_Find_the_K_th_Character_in_String_Game_I {
    public static void main(String[] args) {
        System.out.println(new Solution3304().kthCharacter(5));

    }
}
