package Math;
/*You have an array arr of length n where arr[i] = (2 * i) + 1 for all valid values of i (i.e., 0 <= i < n).

In one operation, you can select two indices x and y where 0 <= x, y < n and subtract 1 from arr[x] and add 1 to arr[y] (i.e., perform arr[x] -=1 and arr[y] += 1). The goal is to make all the elements of the array equal. It is guaranteed that all the elements of the array can be made equal using some operations.

Given an integer n, the length of the array, return the minimum number of operations needed to make all the elements of arr equal.

Solved using discussion */

class Solution1551 {
    public int minOperations(int n) {
        return (n*n)/4;
    }
}
public class Math_Med_1551_Minimum_Operations_to_Make_Array_Equal {
    public static void main(String[] args) {
       Solution1551 sol= new Solution1551();
       int n=5;
        System.out.println(sol.minOperations(n));
    }
}
