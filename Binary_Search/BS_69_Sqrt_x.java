package Binary_Search;
class Solution69 {
    public int mySqrt(int x) {
        long low=1,high=x;
        int ans=0;
        while(low<=high){
            long  mid=(high+low)/2;
            long val=mid*mid;
            if((val)<=x){
                low=mid+1;
                ans=(int)mid;
            }
            else high=mid-1;

        }
        return ans;

    }
}
public class BS_69_Sqrt_x {
    public static void main(String[] args) {
        System.out.println(new Solution69().mySqrt(456));

    }
}
