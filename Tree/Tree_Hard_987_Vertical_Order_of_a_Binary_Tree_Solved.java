package Tree;

import java.util.*;

class Solution987 {

    public void solve(Map<Integer, List<int[]>> map, TreeNode root, int col, int row) {
        if (root == null) return;

        map.putIfAbsent(col, new ArrayList<>());
        map.get(col).add(new int[]{row, root.val});

        solve(map, root.left, col - 1, row + 1);
        solve(map, root.right, col + 1, row + 1);
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {

        Map<Integer, List<int[]>> map = new TreeMap<>();
        List<List<Integer>> result = new ArrayList<>();

        solve(map, root, 0, 0);

        for (var entry : map.entrySet()) {
            List<int[]> list = entry.getValue();


            Collections.sort(list, (a, b) -> {
                if (a[0] == b[0]) return a[1] - b[1];
                return a[0] - b[0];
            });

            List<Integer> colList = new ArrayList<>();
            for (int[] arr : list) {
                colList.add(arr[1]);
            }

            result.add(colList);
        }

        return result;
    }
}
public class Tree_Hard_987_Vertical_Order_of_a_Binary_Tree_Solved {
    public static void main(String[] args) {

    }
}
