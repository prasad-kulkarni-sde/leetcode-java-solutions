/* solved using editorial, best answer is below*/

package Arrays;
class Solution2657 {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int []C= new int[A.length];
        int count=0;
        for(int k=0;k<C.length;k++){
            count=0;
            for(int i=0; i<=k;i++){
                for(int j=0;j<=k;j++){
                    if(A[i]==B[j]){
                        count++;
                    }
                }
            }
            C[k]=count;
        }
        return C;
    }
}
public class Arrays_Prob_Med_2657_Find_the_Prefix_Common_Array_of_Two_Arrays {
    public static void main(String[] args) {
        int []A = {1,3,2,4}, B = {3,1,2,4};
        Solution2657 sol= new Solution2657();
        int[] C= sol.findThePrefixCommonArray(A,B);
        for(int i :C){
            System.out.print(i+" ");
        }

    }
}

/*class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n = A.length;
        boolean[] seenA = new boolean[n + 1];
        boolean[] seenB = new boolean[n + 1];
        int[] C = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            seenA[A[i]] = true;
            seenB[B[i]] = true;
            if (seenB[A[i]]) count++;
            if (seenA[B[i]] && A[i] != B[i]) count++;
            C[i] = count;
        }
        return C;
    }
}    */