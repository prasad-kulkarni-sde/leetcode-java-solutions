package Tree;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

class Solution2385 {
    public void markParent(TreeNode root, Map<TreeNode, TreeNode> map, TreeNode[] temp, int start) {
        if (root == null) return;

        if (root.left != null) {
            map.put(root.left, root);
        }
        if (root.right != null) {
            map.put(root.right, root);
        }
        if (root.val == start) temp[0] = root;

        markParent(root.left, map, temp, start);
        markParent(root.right, map, temp, start);
    }

    public int amountOfTime(TreeNode root, int start) {
        Map<TreeNode, TreeNode> map = new HashMap<>();
        Queue<TreeNode> queue = new ArrayDeque<>();
        Map<TreeNode, Boolean> marked = new HashMap<>();
        TreeNode[] temp = new TreeNode[1];

        markParent(root, map, temp, start);

        queue.offer(temp[0]);
        marked.put(temp[0], true);

        int minute = -1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            minute++;

            for (int i = 0; i < size; i++) {
                TreeNode current = queue.poll();

                if (current.left != null && !marked.containsKey(current.left)) {
                    queue.offer(current.left);
                    marked.put(current.left, true);
                }

                if (current.right != null && !marked.containsKey(current.right)) {
                    queue.offer(current.right);
                    marked.put(current.right, true);
                }

                if (map.get(current) != null && !marked.containsKey(map.get(current))) {
                    queue.offer(map.get(current));
                    marked.put(map.get(current), true);
                }
            }
        }

        return minute;
    }
}
public class Tree_Med_2385_Amount_of_Time_for_Binary_Tree_to_Be_Infected {
    public static void main(String[] args) {

    }
}
