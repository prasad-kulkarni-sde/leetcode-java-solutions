package Binary_Search;
class Solution_gfg_3 {
    public int nthRoot(int n, int m) {

        long low=1,high=m;
        int ans=0;
        while(low<=high){
            long  mid=(high+low)/2;
            long val= (int)Math.pow(mid,n);
            if((val)<=m){
                low=mid+1;
                ans=(int)mid;
            }
            else high=mid-1;


        }
        if(Math.pow(ans,n)!=m)return -1;
        return ans;

    }
}
public class BS_GFG_Find_nth_root_of_m {
    public static void main(String[] args) {
        System.out.println(new Solution_gfg_3().nthRoot(5,7));

    }
}
