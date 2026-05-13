/* You are given an array of strings names, and an array heights that consists of distinct positive integers. Both arrays are of length n.

For each index i, names[i] and heights[i] denote the name and height of the ith person.

Return names sorted in descending order by the people's heights.

I improvised the solution using chatGPT, in comments is my own solution*/

package Arrays;

import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.TreeMap;

class Solution2418 {
    public String[] sortPeople(String[] names, int[] heights) {
        TreeMap<Integer,String> new_hash= new TreeMap<>(Collections.reverseOrder());
        for(int i=0;i<names.length;i++){
            new_hash.put(heights[i],names[i]);
        }
        int index=0;
        for(String i: new_hash.values()){
            names[index++]=i;
        }
        return names;
    }
}
public class Array_Prob_2418_Sort_the_People {
    public static void main(String[] args) {
       String [] names = {"Mary","John","Emma"};
       int[] heights = {180,165,170};
       Solution2418 sol= new Solution2418();
       sol.sortPeople(names,heights);
       for(String i:names){
           System.out.print(i+" ");
       }

    }
}
/*for(int i=0;i<heights.length-1;i++){
            for(int j=i+1;j<heights.length;j++){
                if(heights[i]<heights[j]){
                    String temp= names[i];
                    names[i]=names[j];
                    names[j]=temp;
                    int temp1= heights[i];
                    heights[i]=heights[j];
                    heights[j]=temp1;
                }
            }
        }
        return names;*/