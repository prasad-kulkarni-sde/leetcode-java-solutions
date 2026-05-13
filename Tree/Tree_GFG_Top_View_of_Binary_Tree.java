package Tree;


import java.util.*;

class Solution_GFG_02 {
    public ArrayList<Integer> topView(TreeNode root) {
        ArrayList<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair> queue = new LinkedList<>();

        queue.add(new Pair(root, 0));

        while (!queue.isEmpty()) {
            Pair p = queue.poll();
            TreeNode curr = p.node;
            int hd = p.state;


            if (!map.containsKey(hd)) {
                map.put(hd, curr.val);
            }

            if (curr.left != null) {
                queue.add(new Pair(curr.left, hd - 1));
            }

            if (curr.right != null) {
                queue.add(new Pair(curr.right, hd + 1));
            }
        }

        for (int val : map.values()) {
            result.add(val);
        }

        return result;
    }
}
public class Tree_GFG_Top_View_of_Binary_Tree {
    public static void main(String[] args) {
        
    }
}
