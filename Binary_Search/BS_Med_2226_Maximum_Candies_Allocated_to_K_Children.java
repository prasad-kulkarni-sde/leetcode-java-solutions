package Binary_Search;
class Solution2226 {
    public boolean is_it(int[]candies,int mid,long k){
        long count=0;
        for(int i:candies){
            count+=i/mid;
        }
        return count >= k;
    }
    public int maximumCandies(int[] candies, long k) {
        int low=1,high=0;
        for(int i:candies)high=Math.max(high,i);

        while(low<=high){
            int mid=(low+high)/2;

            if(is_it(candies,mid,k)){
                low=mid+1;
            }
            else {
                high = mid - 1;
            }
        }
        return high;
    }

}
public class BS_Med_2226_Maximum_Candies_Allocated_to_K_Children {
    public static void main(String[] args) {
        System.out.println(new Solution2226().maximumCandies(new int[]{2,5},11));

    }
}
