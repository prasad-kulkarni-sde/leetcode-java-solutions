package Two_Pointers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution1630 {
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        int count=0;
        int limit=0;
        List<Boolean>is_it= new ArrayList<>();
        while(count<l.length){
            List<Integer> list= new ArrayList<>();
            for(int i=l[count];i<=r[count];i++){
                list.add(nums[i]);
            }
            Collections.sort(list);
            int diff= list.get(1)-list.get(0);
            for(int i=1;i<list.size(); i++){
               if ((list.get(i)-list.get(i-1))!=diff){
                   limit=1;
                   is_it.add(false);
                   break;
               }
            }
            if (limit==0) is_it.add(true);
            limit=0;
            count++;
        }
        return is_it;

    }
}
public class TP_Med_1630_Arithmetic_Subarrays {
    public static void main(String[] args) {
        int[]nums={4,6,5,9,3,7};
        int[]l={0,0,2};
        int[]r={2,3,5};
        System.out.println(new Solution1630().checkArithmeticSubarrays(nums,l,r));

    }
}

/* Optimal Solution
*
* class Solution {
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> ans = new ArrayList<>();

        for (int q = 0; q < l.length; q++) {
            int left = l[q];
            int right = r[q];

            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;

            for (int i = left; i <= right; i++) {
                min = Math.min(min, nums[i]);
                max = Math.max(max, nums[i]);
            }

            int n = right - left + 1;
            // If range is 1 or 2 elements → always AP
            if (n <= 2) {
                ans.add(true);
                continue;
            }

            // Check if (max - min) is divisible by (n-1)
            if ((max - min) % (n - 1) != 0) {
                ans.add(false);
                continue;
            }

            int diff = (max - min) / (n - 1);

            HashSet<Integer> set = new HashSet<>();
            for (int i = left; i <= right; i++) {
                set.add(nums[i]);
            }

            boolean ok = true;
            int curr = min;
            for (int i = 0; i < n; i++) {
                if (!set.contains(curr)) {
                    ok = false;
                    break;
                }
                curr += diff;
            }

            ans.add(ok);
        }

        return ans;
    }
}
*/