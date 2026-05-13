package Two_D_Arrays;
class Solution1672 {
    public int maximumWealth(int[][] accounts) {
        int max=0;

        for (int[] account : accounts) {
            int sum = 0;
            for (int i : account) {
                sum += i;
            }
            max = Math.max(sum, max);
        }
        return max;

    }
}
public class Two_D_1672_Richest_Customer_Wealth {
    public static void main(String[] args) {
        int[][]accounts = {{1,2,3},{3,2,1}};
        System.out.println(new Solution1672().maximumWealth(accounts));

    }
}
