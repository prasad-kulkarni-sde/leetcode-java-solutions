package Arrays;

import java.util.ArrayList;
import java.util.List;

class Solution1441 {
    public List<String> buildArray(int[] target, int n) {
        List<String>list= new ArrayList<>();
        int index=0,count=0;
        for(int i=1;i<=n;i++){
            if(index<target.length && target[index]==i){
                list.add("Push");
                index++;
                count+=1;
            }
            else{
                list.add("Push");
                list.add("Pop");
            }
            if(count==target.length)break;
        }
        return list;

    }
}
public class Array_Prob_Med_1441_Build_an_Array_With_Stack_Operations {
    public static void main(String[] args) {
        int[]target = {1,2,3};
        int n= 3;
        System.out.println(new Solution1441().buildArray(target,n));

    }
}
