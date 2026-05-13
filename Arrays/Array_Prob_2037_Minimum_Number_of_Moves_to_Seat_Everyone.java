package Arrays;/* I had to find ways to make students array's element equlat to seats's array's elements, did it on my own : )*/

import java.util.Arrays;

class Solution2037 {
    public int minMovesToSeat(int[] seats, int[] students) {
        Arrays.sort(seats);
        Arrays.sort(students);
        int target = 0;
        for (int i = 0; i < seats.length; i++) {
                target+= Math.abs(seats[i]-students[i]);
            }
        return target;
    }
}


public class Array_Prob_2037_Minimum_Number_of_Moves_to_Seat_Everyone {
    public static void main(String[] args) {
        int[]seats = {4,1,5,9};
        int[]students = {1,3,2,6};
        Solution2037 sol= new Solution2037();
        int count=sol.minMovesToSeat(seats,students);
        System.out.println(count);

    }
}
