package Arrays;/*You have a bomb to defuse, and your time is running out! Your informer will provide you with a circular array code of length of n and a key k.

To decrypt the code, you must replace every number. All the numbers are replaced simultaneously.

If k > 0, replace the ith number with the sum of the next k numbers.
If k < 0, replace the ith number with the sum of the previous k numbers.
If k == 0, replace the ith number with 0.
As code is circular, the next element of code[n-1] is code[0], and the previous element of code[0] is code[n-1].

Given the circular array code and an integer key k, return the decrypted code to defuse the bomb!

I solved it on my own*/

class Solution1652 {
    public int[] decrypt(int[] code, int k) {
        int []decrypt= new int[code.length];
        int index=0;
        if(k==0){
            return decrypt;
        }
        for(int i=0;i<code.length;i++){
            if(k>0){
                int m=k;
                index=i+1;
                while(m>0){
                    if(index==code.length){
                        index=0;
                        decrypt[i]+= code[index++];
                    }
                    else{
                        decrypt[i]+= code[index++];
                    }
                    m--;
                }

            }
            else{
                index=i-1;
                int n=k;
                while(n<0){
                    if(index<0){
                        index=code.length-1;
                        decrypt[i]+= code[index--];
                    }
                    else{
                        decrypt[i]+= code[index--];
                    }
                    n++;
                }

            }

        }
        return decrypt;
    }

}



public class Array_Prob_1652_Defuse_the_Bomb {
    public static void main(String[] args) {
         int[]code = {5,7,1,4};
         int k = 3;
         Solution1652 sol= new Solution1652();
         int[]arr2= sol.decrypt(code,3);
         for(int i:arr2){
             System.out.print(i+" ");
         }
    }
}
