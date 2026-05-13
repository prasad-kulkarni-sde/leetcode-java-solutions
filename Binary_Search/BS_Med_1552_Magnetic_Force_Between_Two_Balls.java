package Binary_Search;
import java.util.Arrays;
class Solution1552 {
    public boolean is_it(int[]position,int m,int mid){
        int count=1;int last=0;
        for(int i=1;i<position.length;i++){
            if(Math.abs(position[last]-position[i])>=mid){
                count++;
                last=i;
            }
            if(count>=m)return true;
        }
        return false;
    }
    public int maxDistance(int[] position, int m) {

        Arrays.sort(position);
        int low=1,high=position[position.length-1];

        while(low<=high){
            int mid=(low+high)/2;
            if(is_it(position,m,mid))low=mid+1;
            else high=mid-1;
        }
        return high;

    }
}
public class BS_Med_1552_Magnetic_Force_Between_Two_Balls {
    public static void main(String[] args) {
        System.out.println(new Solution1552().maxDistance(new int[]{5,4,3,2,1,1000000000},2));

    }
}
