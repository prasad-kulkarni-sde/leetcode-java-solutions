package Arrays;/* I needed to increment X's value based on operation written in array, I did it easily on my own (though took some time)*/

class Solution2011 {
    public int finalValueAfterOperations(String[] operations) {
        int X=0;
        for(String i: operations){
            if(i.equals("++X")){
                ++X;
            }
            if(i.equals("--X")){
                --X;
            }
            if(i.equals("X--")){
                X--;
            }
            else if(i.equals("X++")){
                X++;
            }
        }
        return X;
    }
}

public class Array_Prob_2011_Final_Value_of_Variable_After_Performing_Operations {
    public static void main(String[] args) {
        String []abc= {"X++","X--","++X"};
        Solution2011 sol= new Solution2011();
        int X=sol.finalValueAfterOperations(abc);
        System.out.println(X);


    }
}
