package Two_D_Arrays;

import java.util.ArrayList;
import java.util.List;

class Solution119 {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> list= new ArrayList<>();
        for(int i=0;i<=rowIndex;i++){
            List<Integer>list1= new ArrayList<>();
            for(int j=0;j<i+1;j++){
                if(j==0 || j==i) list1.add(1);
                else list1.add((list.get(i-1).get(j) )+ (list.get(i-1).get(j-1)));
            }
            list.add(list1);
            if(i==rowIndex) break;
        }
        return list.get(rowIndex);

    }
}
public class Two_D_119_Pascal_Triangle_II {
    public static void main(String[] args) {
        System.out.println(new Solution119().getRow(5));

    }
}
