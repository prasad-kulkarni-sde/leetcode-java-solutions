package Arrays;/*let's say the given array is [1,2,3,4] and the pairs are going to be [1,2] and [3,4].. that's right, you take two elements and another two
  elements until the end of the array.. and what you are expected to do is.. take the first pair [1,2] and this means there should be
   ONLY ONE '2' as the first element of the array which you gonna give as the answer, then take the second pair [3,4] and this means,
    there are going to be THREE '4s' next to each other as the following elements of the array which you gonna give as the answer, so is
     gonna look like this 2,4,4,4] -> the first element is ONLY ONE '2' from which we got from the first pair and the following THREE '4s' we go
       from our second pair.. you are welcome i DID IT ON MY OWN */



class Solution1313 {
    public int[] decompressRLElist(int[] nums) {
        int index=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(i%2==0){
                count+=nums[i];
            }
        }
        int[] decompressed=new int [count];
        for(int i=1;i<nums.length;i+=2){
            int current= nums[i-1];
            while(current!=0){
                decompressed[index++]=nums[i];
                current--;
            }
        }
        return decompressed;
    }
}
public class Array_Prob_1313_Decompress_Run_Length_Encoded_List {
    public static void main(String[] args) {
      int [] nums= {1,2,3,4};
      Solution1313 sol= new Solution1313();
      int[] arr2= sol.decompressRLElist(nums);
      for(int i: arr2){
          System.out.print(i+" ");
      }
    }
}
