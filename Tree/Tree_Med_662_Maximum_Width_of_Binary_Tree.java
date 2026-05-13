package Tree;

import java.util.LinkedList;
import java.util.Queue;


class Solution662 {
    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) return 0;

        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));

        int maxWidth = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            long first = q.peek().state;
            long last = first;

            for (int i = 0; i < size; i++) {
                Pair p = q.poll();
                TreeNode node = p.node;
                long idx = p.state - first;

                if (i == size - 1) last = idx;

                if (node.left != null)
                    q.offer(new Pair(node.left, (int) ((int)2 * idx)));

                if (node.right != null)
                    q.offer(new Pair(node.right, (int) (2 * idx + 1)));
            }

            maxWidth = Math.max(maxWidth, (int)(last + 1));
        }

        return maxWidth;
    }
}


public class Tree_Med_662_Maximum_Width_of_Binary_Tree {
    public static void main(String[] args) {

    }
}
