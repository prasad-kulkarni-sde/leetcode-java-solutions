package Cyclic_sort;

import java.util.ArrayList;
import java.util.List;

class Solution448 {
    public List<Integer> findDisappearedNumbers(int[] arr) {
        int i=0;


        while (i<arr.length){
            int correct=arr[i]-1;
            if(arr[i]!=arr[correct]){
                int temp=arr[i];
                arr[i]=arr[correct];
                arr[correct]=temp;
            }
            else i++;
        }
        List<Integer>list= new ArrayList<>();
        for(i=0;i<arr.length;i++){
            if(arr[i]-1!=i)list.add(i+1);

        }
        return list;

    }
}
public class CS_448_Find_All_Numbers_Disappeared_in_an_Array {
    public static void main(String[] args) {
        int[]arr= new int[]{4,3,2,7,8,2,3,1};
        System.out.println(new Solution448().findDisappearedNumbers(arr));

    }
}
