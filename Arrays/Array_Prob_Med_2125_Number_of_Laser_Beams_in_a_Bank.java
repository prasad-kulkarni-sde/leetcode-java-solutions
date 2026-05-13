/*Anti-theft security devices are activated inside a bank. You are given a 0-indexed binary string array bank representing the floor plan of the bank, which is an m x n 2D matrix. bank[i] represents the ith row, consisting of '0's and '1's. '0' means the cell is empty, while'1' means the cell has a security device.

There is one laser beam between any two security devices if both conditions are met:

The two devices are located on two different rows: r1 and r2, where r1 < r2.
For each row i, where r1 < i < r2, there are no security devices in the ith row.
Laser beams are independent, i.e., one beam does not interfere nor join with another.

Return the total number of laser beams in the bank.

Tried hard but was unable to solve it, did solve using chatGPT*/

package Arrays;
class Solution2125 {
    public int numberOfBeams(String[] bank) {
        int prev = 0;
        int sum = 0;

        for (String row : bank) {

            int devices = 0;
            for (char c : row.toCharArray()) {
                if (c == '1') devices++;
            }

            if (devices > 0) {
                sum += prev * devices;
                prev = devices;
            }
        }

        return sum;
    }
}

public class Array_Prob_Med_2125_Number_of_Laser_Beams_in_a_Bank {
    public static void main(String[] args) {
        String[]bank = {"011001","000000","010100","001000"};
        Solution2125 sol= new Solution2125();
        System.out.println(sol.numberOfBeams(bank));
    }
}
