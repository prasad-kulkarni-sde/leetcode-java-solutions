package Arrays;

class Solution1475 {
    public void finalPrices(int[] prices) {
        int[] answers= new int[prices.length];
        answers[prices.length-1]= prices[prices.length-1];
        for(int i=0; i<prices.length;i++){
            for(int j=i+1;j<prices.length;j++){
                if(prices[j]<= prices[i] && i<j){
                    answers[i]= prices[i]-prices[j];
                    break;
                }
                else{
                    answers[i]=prices[i];
                }
            }
        }
        for(int i: answers){
            System.out.print(i+ " ");
        }
    }
}
public class Array_Prob_1475_Final_Prices_With_a_Special_Discount_in_a_Shop {
    public static void main(String[] args) {

        int[]prices = {8,4,6,2,3};
        Solution1475 sol= new Solution1475();
        sol.finalPrices(prices);
    }
}
