package Two_D_Arrays;
class Solution1701 {
    public double averageWaitingTime(int[][] customers) {
        double curr=customers[0][0],total=0;
        double n=customers.length;
        for (int[] customer : customers) {
            if (curr < customer[0]) curr = customer[0] + customer[1];
            else curr += customer[1];
            double wait = curr - customer[0];
            total += wait;
        }
        return total/n;

    }
}
public class Two_D_Med_1701_Average_Waiting_Time {
    public static void main(String[] args) {
        int[][]customers={{5,2},{5,4},{10,3},{20,1}};
        System.out.println(new Solution1701().averageWaitingTime(customers));

    }
}
