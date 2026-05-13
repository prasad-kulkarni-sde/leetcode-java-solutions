package HashSet;

import java.util.HashSet;
import java.util.Set;

class Solution3668 {
    public int[] recoverOrder(int[] order, int[] friends) {
        Set<Integer> set= new HashSet<>();
        int index=0;
        int[]arr= new int[friends.length];
        for(int i: friends) set.add(i);
        for(int i: order) if(set.contains(i)) arr[index++]=i;
        return arr;


    }
}
public class HashSet_3668_Restore_Finishing_Order {
    public static void main(String[] args) {
        int[]order = {3,1,2,5,4}, friends = {1,3,4};
        int[]arr= new Solution3668().recoverOrder(order,friends);
        for(int i : arr) System.out.print(i+" ");

    }
}
