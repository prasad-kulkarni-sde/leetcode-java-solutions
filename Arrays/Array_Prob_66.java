package Arrays;/* Problem was incrementing the unit digit element by one, just like adding one to whole value in that array,
*  like array numbers is one whole int, took 3.5 hrs, still only passed 104 testcases out of 111
*  in-comment code is mine
*  Solved with the help of chatGPT*/

/*class Solution66 {
    public int[] plusOne(int[] digits) {
        int x= digits[digits.length-1]+1;
        int o=0;
        int count=-1;
            while(x>0){
                x/=10;
                count++;
            }
        for (int i = 0; i < digits.length ; i++) {
            if ( (digits[i]!=9) && (digits.length!=1) && (digits[digits.length-1]==9)){
                count=0;
                break;
            }
        }

        System.out.println("count :"+count);
        int [] result= new int[digits.length+count];

        for (int i = 0; i < digits.length; i++) {
            if (count == 0 && i != digits.length - 1 && digits[digits.length - 1] != 9) {
                result[i] = digits[i];
            } else if (count==0 && i == digits.length - 1 && digits[digits.length - 1] != 9) {
                result[i] = digits[i] + 1;
                return result;
            }
            else {
                int p= digits[i];
                o= o*10+p;
                }
            }
        System.out.println(o);
        o+=1;
        int l= result.length-1;
        while(o>0){
            int q= o%10;
            result[l]=q;
            o/=10;
            l--;
        }
        for (int ar: result){
            System.out.print(ar+ " ");
        }
        return result;
        }

    }

    public class Array_Prob_66 {
        public static void main(String[] args) {
            int []arr= new int[] {8,9,9,9};
            Solution66 sol= new Solution66();
            sol.plusOne(arr);
        }
    }*/

class Solution66 {
    public int[] plusOne(int[] digits) {
        int n = digits.length;

        for (int i = n - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }

        int[] result = new int[n + 1];
        result[0] = 1;
        return result;
    }
}

public class Array_Prob_66 {
    public static void main(String[] args) {
        int[] arr = new int[]{8, 9, 9, 9};
        Solution66 sol = new Solution66();
        int [] result= sol.plusOne(arr);
        for (int ar: result){
            System.out.print(ar+ " ");
        }
    }
}

