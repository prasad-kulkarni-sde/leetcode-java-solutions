package Two_D_Arrays;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;


class Solution1424 {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {

        Map<Integer, List<Integer>> diag = new HashMap<>();
        int total = 0;

        for (int r = 0; r < nums.size(); r++) {
            for (int c = 0; c < nums.get(r).size(); c++) {
                diag.computeIfAbsent(r + c, k -> new ArrayList<>())
                        .add(nums.get(r).get(c));
                total++;
            }
        }

        int[] result = new int[total];
        int idx = 0;

        for (int d = 0; d <= Collections.max(diag.keySet()); d++) {
            List<Integer> list = diag.get(d);
            for (int i = list.size() - 1; i >= 0; i--) {
                result[idx++] = list.get(i);
            }
        }

        return result;
    }
}
public class Two_D_Med_1424_Diagonal_Traverse_II {
    public static void main(String[] args) {
        List<List<Integer>>nums = new ArrayList<>();
        List<Integer>list= new ArrayList<>();
        List<Integer>list1= new ArrayList<>();
        List<Integer>list2= new ArrayList<>();

        list.add(14);
        list.add(12);
        list.add(19);
        list.add(16);
        list.add(9);
        list1.add(13);
        list1.add(14);
        list1.add(15);
        list1.add(8);
        list1.add(11);
        list1.add(16);
        list2.add(11);
        list2.add(13);
        list2.add(1);

        nums.add(list);
        nums.add(list1);
        nums.add(list2);
        int[]arr=new Solution1424().findDiagonalOrder(nums);
        for(int i:arr) System.out.print(i+" ");

    }
}


/*14 12 19 16 9
13 14 15 8 11
11 13 1*/


/// optimal soln

/*class Solution {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {

        Map<Integer, List<Integer>> groups = new HashMap<>();

      int n = 0;
        for (int row = nums.size() - 1; row >= 0; row--) {
            for (int col = 0; col < nums.get(row).size(); col++) {
                int diagonal = row + col;
                if (!groups.containsKey(diagonal)) {
                    groups.put(diagonal, new ArrayList<Integer>());
                }

                groups.get(diagonal).add(nums.get(row).get(col));
                n++;
            }
        }

        int[] result = new int[n];
        int idx = 0,curr=0;


          while (groups.containsKey(curr)) {
            for (int num : groups.get(curr)) {
                result[idx] = num;
                idx++;
            }

            curr++;
        }

        return result;
    }
}*/

// optimal soln -2
/**class Solution {
 public int[] findDiagonalOrder(List<List<Integer>> nums) {
 Queue<Pair<Integer, Integer>> queue = new LinkedList();
 queue.offer(new Pair(0, 0));
 List<Integer> ans = new ArrayList();

 while (!queue.isEmpty()) {
 Pair<Integer, Integer> p = queue.poll();
 int row = p.getKey();
 int col = p.getValue();
 ans.add(nums.get(row).get(col));

 if (col == 0 && row + 1 < nums.size()) {
 queue.offer(new Pair(row + 1, col));
 }

 if (col + 1 < nums.get(row).size()) {
 queue.offer(new Pair(row, col + 1));
 }
 }

 int[] result = new int[ans.size()];
 int i = 0;
 for (int num : ans) {
 result[i] = num;
 i++;
 }

 return result;
 }
 }*/