package Sliding_Window_and_two_pointers;
/*There are several cards arranged in a row, and each card has an associated number of points. The points are given in the integer array cardPoints.

In one step, you can take one card from the beginning or from the end of the row. You have to take exactly k cards.

Your score is the sum of the points of the cards you have taken.

Given the integer array cardPoints and the integer k, return the maximum score you can obtain.

Did it using striver's video
*/
class Solution1423 {
    public int maxScore(int[] cardPoints, int k) {
        int sum=0,index=cardPoints.length-1;
        for(int i=0;i<k;i++){
            sum+=cardPoints[i];
        }
        int max=sum;
        for (int i = k-1; i >=0 ; i--) {
            sum-=cardPoints[i];
            sum+=cardPoints[index];
            max=Math.max(sum,max);
            index--;
        }
        return max;
    }
}
public class SL_TP_Med_1423_Maximum_Points_You_Can_Obtain_from_Cards {
    public static void main(String[] args) {
        int[]cardPoints = {1,2,3,4,5,6,1};
        int k=3;
        System.out.println(new Solution1423().maxScore(cardPoints, k));
    }
}
