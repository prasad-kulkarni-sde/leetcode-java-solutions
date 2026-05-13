package Arrays;/* Needed to return the number of employees achieving or overachieving targets, easily did it on my own*/

class Solution2798 {
    public int numberOfEmployeesWhoMetTarget(int[] hours, int target) {
        int count=0;
        for(int i: hours){
            if(i>=target){
                count++;
            }
        }
        return count;
    }
}
public class Array_Prob_2798_Number_of_Employees_Who_Met_the_Target {
    public static void main(String[] args) {
      int []nums= {44,45,48,49,40};
      int target=45;
      Solution2798 sol= new Solution2798();
      int count= sol.numberOfEmployeesWhoMetTarget(nums,target);
        System.out.println("count of employee achieving target is "+count);
    }
}
