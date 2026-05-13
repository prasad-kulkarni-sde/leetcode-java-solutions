package Arrays;
class Solution189 {
    public static void reversing_in_place_array(int []arr, int m, int n){
        int last_index= n;
        for (int i = m; i <= n; i++) {
            if (i>=last_index){
                return;
            }
            int temp=arr[last_index];
            arr[last_index]=arr[i];
            arr[i]=temp;
            last_index--;
        }
    }
    public int[] rotate(int[] arr, int k) {
        k=k%arr.length;
        reversing_in_place_array(arr,arr.length-k,arr.length-1);
        reversing_in_place_array(arr,0,arr.length-k-1);

        reversing_in_place_array(arr,0, arr.length-1);
        return arr;


    }


}
public class Arrays_Prob_Med_189_Rotate_Array {
    public static void main(String[] args) {
        int[]nums=new Solution189().rotate(new int[] {1,2,3,4,5,6,7},3);
        for(int i:nums) System.out.print(i+" ");
    }
}
