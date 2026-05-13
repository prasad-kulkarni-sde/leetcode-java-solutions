package Recursion;

import java.util.Set;
import java.util.TreeSet;

class Solution2094 {
    public void solve(int[] digits, boolean[] used, int num, int len, Set<Integer> set) {

        if (len == 3) {
            if (num % 2 == 0) {
                set.add(num);
            }
            return;
        }

        for (int i = 0; i < digits.length; i++) {
            if (used[i]) continue;

            if (len == 0 && digits[i] == 0) continue;

            used[i] = true;
            solve(digits, used, num * 10 + digits[i], len + 1, set);
            used[i] = false;
        }
    }

    public int[] findEvenNumbers(int[] digits) {
        Set<Integer> set = new TreeSet<>();
        boolean[] used = new boolean[digits.length];

        solve(digits, used, 0, 0, set);

        return set.stream().mapToInt(Integer::intValue).toArray();
    }
}
public class Recursion_2094_Finding_3_Digit_Even_Numbers {
    public static void main(String[] args) {
        int[]arr=new Solution2094().findEvenNumbers(new int[]{3,2,5,2});
        for(int i:arr) System.out.print(i+" ");

    }
}
