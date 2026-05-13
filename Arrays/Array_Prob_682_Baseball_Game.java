package Arrays;/*
*
* You are keeping the scores for a baseball game with strange rules. At the beginning of the game, you start with an empty record.

You are given a list of strings operations, where operations[i] is the ith operation you must apply to the record and is one of the following:

An integer x.
Record a new score of x.
'+'.
Record a new score that is the sum of the previous two scores.
'D'.
Record a new score that is the double of the previous score.
'C'.
Invalidate the previous score, removing it from the record.
Return the sum of all the scores on the record after applying all the operations.

The test cases are generated such that the answer and all intermediate calculations fit in a 32-bit integer and that all operations are valid.

 I did it on my own*/

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class Solution682 {
    public int calPoints(String[] operations) {
        int sum=0;
        List<Integer> list= new ArrayList<>();
        for (String operation : operations) {
            switch (operation) {
                case "C" -> list.removeLast();
                case "+" -> list.add(list.getLast() + list.get(list.size() - 2));
                case "D" -> list.add(list.getLast() * 2);
                default -> {

                    list.add(Integer.valueOf(operation));
                }
            }
        }
        for(int i: list){
            sum+=i;
        }
        return sum;
    }
}

public class Array_Prob_682_Baseball_Game {
    public static void main(String[] args) {
      String []ops = {"5","2","C","D","+"};
      Solution682 sol= new Solution682();
      int sum= sol.calPoints(ops);
        System.out.println(sum);
    }
}
