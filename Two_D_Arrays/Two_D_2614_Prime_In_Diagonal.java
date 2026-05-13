package Two_D_Arrays;
class Solution2614 {
    public int diagonalPrime(int[][] nums) {

        int greater=0,j=0,m=nums.length-1;
        for(int i=0;i<nums.length;i++){
            boolean first_loop=false;
            if(nums[i][j]>greater ){
                for(int k=2;k<=(nums[i][j])/2;k++){
                    if (nums[i][j] % k == 0) {
                        first_loop = true;
                        break;
                    }
                }
            }

            if(!first_loop && nums[i][j]>greater){

                greater= nums[i][j];

            }

            boolean second_loop=false;
            if(nums[m][i]>greater){
                for(int k=2;k<=(nums[m][i])/2;k++){
                    if (nums[m][i] % k == 0) {
                        second_loop = true;
                        break;
                    }
                }
            }

            if(!second_loop && nums[m][i]>greater){
                greater= nums[m][i];
            }
            j++;
            m--;

        }
        if(greater==1) return 0;
        return greater;
    }
}
public class Two_D_2614_Prime_In_Diagonal {
    public static void main(String[] args) {
        int[][]nums = {{1,2,3},{5,6,7},{9,10,11}};
        System.out.println(new Solution2614().diagonalPrime(nums));

    }
}
