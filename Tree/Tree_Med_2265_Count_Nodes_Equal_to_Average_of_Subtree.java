package Tree;
class Solution2265 {

    int result = 0;

    public int[] solve(TreeNode root) {
        if (root == null) {
            return new int[]{0, 0};
        }

        int[] left = solve(root.left);
        int[] right = solve(root.right);

        int sum = left[0] + right[0] + root.val;
        int count = left[1] + right[1] + 1;

        if (sum / count == root.val) {
            result++;
        }

        return new int[]{sum, count};
    }

    public int averageOfSubtree(TreeNode root) {
        solve(root);
        return result;
    }
}
public class Tree_Med_2265_Count_Nodes_Equal_to_Average_of_Subtree {
    public static void main(String[] args) {

    }
}
