package Two_D_Arrays;

import java.util.ArrayList;
import java.util.List;

class Solution118 {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> list= new ArrayList<>();
        for(int i=0;i<numRows;i++){
            List<Integer>list1= new ArrayList<>();
            for(int j=0;j<i+1;j++){
                if(j==0 || j==i) list1.add(1);
                else list1.add((list.get(i-1).get(j) )+ (list.get(i-1).get(j-1)));
            }
            list.add(list1);
        }
        return list;

    }
}
public class Two_D_118_Pascal_Triangle {
    public static void main(String[] args) {
        System.out.println(new Solution118().generate(5));

    }
}
