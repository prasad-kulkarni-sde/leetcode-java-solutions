package Two_Pointers;
///  omo
class Solution11 {
    public int maxArea(int[] height) {
        int max=Integer.MIN_VALUE,l=0,r=height.length-1,curr_max=0;
        while(r>l){
            curr_max= (r-l)*(Math.min(height[r],height[l]));
            max= Math.max(max,curr_max);
            if(height[l]<=height[r])l++;
            else r--;
        }
        return max;
    }
}
public class TP_Med_11_Container_With_Most_Water {
    public static void main(String[] args) {
        int[]height = {1,8,6,2,5,4,8,3,7};
        System.out.println(new Solution11().maxArea(height));

    }
}
