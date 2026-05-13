package Math;

/*
* Given a positive integer n, return the smallest positive integer that is a multiple of both 2 and n.
  I did it on  my own*/
class Solution2413 {
    public int smallestEvenMultiple(int n) {
        if(n%2==0){
            return n;
        }
        else{
            return n*2;
        }

    }
}
public class Math_2413_Smallest_Even_Multiple {
    public static void main(String[] args) {
        Solution2413 sol= new Solution2413();
        int n=5;
        System.out.println(sol.smallestEvenMultiple(n));

    }
}
