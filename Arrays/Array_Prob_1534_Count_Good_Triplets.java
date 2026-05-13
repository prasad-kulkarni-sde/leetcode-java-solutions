package Arrays;/*Given an array of integers arr, and three integers a, b and c. You need to find the number of good triplets.

        A triplet (arr[i], arr[j], arr[k]) is good if the following conditions are true:

        0 <= i < j < k < arr.length
|arr[i] - arr[j]| <= a
|arr[j] - arr[k]| <= b
|arr[i] - arr[k]| <= c
Where |x| denotes the absolute value of x.

Return the number of good triplets. I did it on my own, but took 19 m/s, then modified it by looking at other solutions, at 9 m/s now */

class Solution1534 {
    public int countGoodTriplets(int[] arr, int a, int b, int c) {
        int count=0;
        for(int i=0;i<arr.length-2;i++){
            for(int j=i+1;j<arr.length-1;j++){
                if(Math.abs(arr[i]-arr[j])>a){continue;}
                for(int k=j+1;k<arr.length;k++){
                    if(Math.abs(arr[j] - arr[k]) <= b && Math.abs(arr[i] - arr[k]) <= c){
                        count++;
                    }
                }
            }
        }
        return count;
    }
}

public class Array_Prob_1534_Count_Good_Triplets {
    public static void main(String[] args) {
        int[]arr = {3,0,1,1,9,7};
        int a = 7, b = 2, c = 3;
        Solution1534 sol= new Solution1534();
        int count= sol.countGoodTriplets(arr,a,b,c);
        System.out.println(count);


    }
}
