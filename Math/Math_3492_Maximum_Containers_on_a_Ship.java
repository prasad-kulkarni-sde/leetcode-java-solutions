package Math;
/*You are given a positive integer n representing an n x n cargo deck on a ship. Each cell on the deck can hold one container with a weight of exactly w.

However, the total weight of all containers, if loaded onto the deck, must not exceed the ship's maximum weight capacity, maxWeight.

Return the maximum number of containers that can be loaded onto the ship.
*/
class Solution3492 {
    public int maxContainers(int n, int w, int maxWeight) {
        return Math.min(n*n,maxWeight/w);
    }
}
public class Math_3492_Maximum_Containers_on_a_Ship {
    public static void main(String[] args) {
        int n = 2, w = 3, maxWeight = 15;
        Solution3492 s = new Solution3492();
        System.out.println(s.maxContainers(n,w,maxWeight));

    }
}
