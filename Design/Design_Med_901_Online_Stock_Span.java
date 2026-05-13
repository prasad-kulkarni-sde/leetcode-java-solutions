package Design;

import java.util.ArrayList;
import java.util.List;

class StockSpanner {
    List<Integer> list= new ArrayList<>();
    public StockSpanner() {

    }

    public int next(int price) {
        int count=0,max=0;
        list.add(price);
        for(int i=list.size()-1;i>=0;i--){
            if(list.get(i)<=price)count++;
            else if(count>0 && list.get(i)>price)break;
            max=Math.max(max,count);
        }
        return max;

    }
}

public class Design_Med_901_Online_Stock_Span {
    public static void main(String[] args) {

    }
}
