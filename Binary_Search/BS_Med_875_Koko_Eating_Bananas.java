package Binary_Search;
class Solution875 {
    public int search(int[]piles,int a){
        int count=0;
        for (int pile : piles) {
            count += (int) Math.ceil((double) pile / (double) a);
        }
        return count;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low=1,high=0;
        for(int i:piles)high=Math.max(i,high);

        while(low<=high){
            int mid= (low+high)/2;
            int total=search(piles,mid);
            if(total<=h){
                high=mid-1;
            }
            else low=mid+1;

        }
        return low;

    }
}
public class BS_Med_875_Koko_Eating_Bananas {
    public static void main(String[] args) {
        System.out.println(new Solution875().minEatingSpeed(new int[]{30,11,23,4,20},5));

    }
}
