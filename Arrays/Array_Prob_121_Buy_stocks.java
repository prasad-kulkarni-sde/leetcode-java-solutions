package Arrays;

class Solution121 {

    /*
    * The array elements were giveen as stockprices for particular stock, I needed to return profit value if a stock is purchased at certain
    * array index and sold at different array index, I tried but wasn't able to solve it on my own*/
    public int maxProfit(int[] prices) {
        if (prices.length==1){
            return 0;
        }
        int difference=0;
        int buy_day= Integer.MAX_VALUE;
        for (int price : prices) {
            if (price < buy_day) {
                buy_day = price;
            }
            if ((price - buy_day) > difference) {
                difference = price - buy_day;
            }
        }
        return difference;
    }
}
public class Array_Prob_121_Buy_stocks {

    public static void main(String[] args) {
        int [] prices= {2,1,4};
        Solution121 sol= new Solution121();
        int difference= sol.maxProfit(prices);
        System.out.println(difference);
    }
}
