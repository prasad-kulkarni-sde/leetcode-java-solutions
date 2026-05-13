package Tree;
class Solution865 {

    class Pair {
        TreeNode node;
        int depth;

        Pair(TreeNode node, int depth) {
            this.node = node;
            this.depth = depth;
        }
    }

    public Pair solve(TreeNode root) {
        if (root == null) return new Pair(null, 0);

        Pair left = solve(root.left);
        Pair right = solve(root.right);

        if (left.depth == right.depth) {
            return new Pair(root, left.depth + 1);
        }
        else if (left.depth > right.depth) {
            return new Pair(left.node, left.depth + 1);
        }
        else {
            return new Pair(right.node, right.depth + 1);
        }
    }

    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        return solve(root).node;
    }
}
public class Tree_Med_865_Smallest_Subtree_with_all_the_Deepest_Nodes {
    public static void main(String[] args) {

    }
}
