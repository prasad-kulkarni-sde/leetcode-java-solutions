package Tree;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
 class Codec {
    public String serialize(TreeNode root) {
        if (root == null) return "";

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        StringBuilder s = new StringBuilder();

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();

            if (current == null) {
                s.append("n ");
                continue;
            }

            s.append(current.val + " ");
            queue.add(current.left);
            queue.add(current.right);
        }

        return s.toString();
    }


    public TreeNode deserialize(String s) {
        if (s.equals("")) return null;

        String[] values = s.split(" ");
        TreeNode root = new TreeNode(Integer.parseInt(values[0]));

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        int i = 1;

        while (!queue.isEmpty() && i < values.length) {
            TreeNode current = queue.poll();


            if (!values[i].equals("n")) {
                TreeNode left = new TreeNode(Integer.parseInt(values[i]));
                current.left = left;
                queue.add(left);
            }
            i++;


            if (i < values.length && !values[i].equals("n")) {
                TreeNode right = new TreeNode(Integer.parseInt(values[i]));
                current.right = right;
                queue.add(right);
            }
            i++;
        }

        return root;
    }
}


public class Tree_Hard_297_Serialize_and_Deserialize_Binary_Tree {
    public static void main(String[] args) {

    }
}
