package Binary_Search;
class Solution1539 {
    public int findKthPositive(int[] arr, int k) {
        int low=0, high=arr.length-1;
        while(low<=high){
            int mid= (low+high)/2;
            int missing=arr[mid]-(mid+1);
            if(missing<k)low=mid+1;
            else high=mid-1;
        }
        return low+k;


    }
}
public class BS_1539_Kth_Missing_Positive_Number {
    public static void main(String[] args) {
        System.out.println(new Solution1539().findKthPositive(new int[]{2,3,4,7,11},5));

    }
}

/*class Solution1539 {
/     public int findKthPositive(int[] arr, int k) {
/         int limit= arr[arr.length-1]+k,count=0,index=0;
/         for(int i=1;i<=limit;i++){
/             if(index<arr.length && i==arr[index])index++;
/             else count++;
/             if(count==k)return i;
/         }
/         return -1;
/
/     }
/ }*/