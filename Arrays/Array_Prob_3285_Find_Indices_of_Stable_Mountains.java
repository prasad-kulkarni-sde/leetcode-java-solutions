package Arrays;/*There are n mountains in a row, and each mountain has a height. You are given an integer array height where height[i] represents the height
of mountain i, and an integer threshold.

A mountain is called stable if the mountain just before it (if it exists) has a height strictly greater than threshold. Note that mountain
 0 is not stable. It was too easy, did it on my own*/

import java.util.ArrayList;
import java.util.List;

class Solution3285 {
    public List<Integer> stableMountains(int[] height, int threshold) {
        List<Integer> result = new ArrayList();
        for(int i=1;i<height.length;i++){
            if(height[i-1]>threshold){
                result.add(i);
            }
        }
        return result;
    }
}
public class Array_Prob_3285_Find_Indices_of_Stable_Mountains {
    public static void main(String[] args) {
        int[] height = {1,2,3,4,5};
        int threshold = 2;
        Solution3285 sol= new Solution3285();
        List<Integer> result= sol.stableMountains(height,threshold);
        System.out.println(result);

    }
}
