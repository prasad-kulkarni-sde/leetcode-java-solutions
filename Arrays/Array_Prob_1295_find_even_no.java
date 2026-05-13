package Arrays;/* Question was count Numbers with Even Number of Digits and return the count, did it on my own */

class Solution1295 {
    public int findNumbers(int[] nums) {
        int cnt=0;

        for(int i=0; i<nums.length;i++){
            int p= nums[i];
            int count=0;
            while(p>0){
                count++;
                p/=10;
            }
            if (count%2==0){
                cnt++;
            }
        }
        System.out.println(cnt);
        return cnt;
        }
    }


public class Array_Prob_1295_find_even_no {
    public static void main(String[] args) {
        int p[]= {00,555,666,10,12,79};
        Solution1295 sol= new Solution1295();
        sol.findNumbers(p);

    }
}
