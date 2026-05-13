package Recursion;

import javax.swing.tree.TreeNode;

class Solution60 {

    int count = 0;
    String result = "";

    public void solve(int[] arr, boolean[] used, StringBuilder ans, int n, int k) {



        if (ans.length() == n) {
            count++;

            if (count == k) {
                result = ans.toString();
            }
            return;
        }


        for (int i = 0; i < n; i++) {

            if (used[i]) continue;

            used[i] = true;
            ans.append(arr[i]);

            solve(arr, used, ans, n, k);


            if (!result.isEmpty()) return;


            ans.deleteCharAt(ans.length() - 1);
            used[i] = false;
        }
    }

    public String getPermutation(int n, int k) {

        int[] arr = new int[n];
        for (int i = 1; i <= n; i++) {
            arr[i - 1] = i;
        }

        boolean[] used = new boolean[n];
        StringBuilder ans = new StringBuilder();

        solve(arr, used, ans, n, k);

        return result;
    }
}
public class Recursion_Hard_60_Permutation_Sequence {
    public static void main(String[] args) {
        System.out.println(new Solution60().getPermutation(3,3));

    }
}


/**class Solution {

 public String getPermutation(int n, int k) {
 List<Integer> numbers = new ArrayList<>();
 int fact = 1;

 for (int i = 1; i < n; i++) {
 fact *= i;
 numbers.add(i);
 }
 numbers.add(n);

 k--;

 StringBuilder ans = new StringBuilder();

 while (true) {
 ans.append(numbers.get(k / fact));
 numbers.remove(k / fact);

 if (numbers.size() == 0) break;

 k = k % fact;
 fact = fact / numbers.size();
 }

 return ans.toString();
 }

 }**/