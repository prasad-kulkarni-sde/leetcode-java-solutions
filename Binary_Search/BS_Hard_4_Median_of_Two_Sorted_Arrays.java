package Binary_Search;
class Solution4 {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n= nums1.length,m=nums2.length, a= (m+n)/2, b=a-1;
        int i=0,j=0,count=0;
        int ans1=0,ans2=0;


        while(i<n && j<m){
            if(ans1!=0 && ans2!=0)break;

            if(nums1[i]<nums2[j]){
                if (count==a)ans1=nums1[i];
                if (count==b) ans2=nums1[i];

                count++;
                i++;
            }
            else{
                if (count==a)ans1=nums2[j];
                if (count==b) ans2=nums2[j];
                count++;
                j++;
            }
        }
        while(i<n && (ans1==0 || ans2==0)){
            if (count==a)ans1=nums1[i];
            if (count==b) ans2=nums1[i];

            count++;
            i++;
        }
        while(j<m && (ans1==0 || ans2==0)){
            if (count==a)ans1=nums2[j];
            if (count==b) ans2=nums2[j];
            count++;
            j++;
        }

        if((m+n) %2==0)return  (double)(ans1 +  ans2) / 2.0;
        return ans1;

    }
}
public class BS_Hard_4_Median_of_Two_Sorted_Arrays {
    public static void main(String[] args) {
        System.out.println(new Solution4().findMedianSortedArrays(new int[]{2,3,4,5},new int[]{}));

    }
}
