package Tree;
class Solution1123 {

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

    public TreeNode lcaDeepestLeaves(TreeNode root) {
        return solve(root).node;
    }
}

public class Tree_Med_1123_Lowest_Common_Ancestor_of_Deepest_Leaves {
    public static void main(String[] args) {

    }
}
