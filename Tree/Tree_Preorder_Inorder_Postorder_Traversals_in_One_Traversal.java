package Tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.Arrays;

class Pair {
    TreeNode node;
    int state;

    Pair(TreeNode node, int state) {
        this.node = node;
        this.state = state;
    }
}

class Solution_practice_101 {
    public List<List<Integer>> getTraversals(TreeNode root) {

        List<Integer> pre = new ArrayList<>();
        List<Integer> in = new ArrayList<>();
        List<Integer> post = new ArrayList<>();

        if (root == null) return Arrays.asList(pre, in, post);

        Stack<Pair> stack = new Stack<>();
        stack.push(new Pair(root, 1));

        while (!stack.isEmpty()) {
            Pair curr = stack.pop();

            if (curr.state == 1) {
                // Preorder
                pre.add(curr.node.val);

                curr.state++;
                stack.push(curr);

                if (curr.node.left != null) {
                    stack.push(new Pair(curr.node.left, 1));
                }

            } else if (curr.state == 2) {
                // Inorder
                in.add(curr.node.val);

                curr.state++;
                stack.push(curr);

                if (curr.node.right != null) {
                    stack.push(new Pair(curr.node.right, 1));
                }

            } else {
                // Postorder
                post.add(curr.node.val);
            }
        }

        return Arrays.asList(pre, in, post);
    }
}
public class Tree_Preorder_Inorder_Postorder_Traversals_in_One_Traversal {
    public static void main(String[] args) {

    }
}
