/*You are given a 0-indexed array of strings details. Each element of details provides information about a given passenger compressed into a string of length 15. The system is such that:

The first ten characters consist of the phone number of passengers.
The next character denotes the gender of the person.
The following two characters are used to indicate the age of the person.
The last two characters determine the seat allotted to that person.
Return the number of passengers who are strictly more than 60 years old.

 OMO */

package Arrays;
class Solution2678 {
    public int countSeniors(String[] details) {
        int count=0;
        for (String detail : details) {
            if (Integer.parseInt(detail.substring(11, 13)) > 60) {
                count++;
            }
        }
        return count;


    }
}
public class Array_Prob_2678_Number_of_Senior_Citizens {
    public static void main(String[] args) {
        String []details = {"7868190130M7522","5303914400F9211","9273338290F4010"};
        Solution2678 sol= new Solution2678();
        System.out.println(sol.countSeniors(details));

    }
}
