package Arrays;

class Solution1732 {
    public int largestAltitude(int[] gain) {
        int greatest=0;
        int sample=0;
        for(int i=0;i<gain.length;i++){
            sample+=gain[i];
            if(sample>greatest){
                greatest=sample;
            }
        }
        return greatest;

    }
}

public class Array_Prob_1732_Find_the_Highest_Altitude {
    public static void main(String[] args) {
        int[]gain = {-5,1,5,0,-7};
      Solution1732 sol= new Solution1732();
        int great= sol.largestAltitude(gain);
        System.out.println(great);
    }
}
