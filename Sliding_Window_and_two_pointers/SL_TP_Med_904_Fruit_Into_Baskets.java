package Sliding_Window_and_two_pointers;

import java.util.*;
/*You are visiting a farm that has a single row of fruit trees arranged from left to right. The trees are represented by an integer array fruits where fruits[i] is the type of fruit the ith tree produces.

You want to collect as much fruit as possible. However, the owner has some strict rules that you must follow:

You only have two baskets, and each basket can only hold a single type of fruit. There is no limit on the amount of fruit each basket can hold.
Starting from any tree of your choice, you must pick exactly one fruit from every tree (including the start tree) while moving to the right. The picked fruits must fit in one of your baskets.
Once you reach a tree with fruit that cannot fit in your baskets, you must stop.
Given the integer array fruits, return the maximum number of fruits you can pick.*/
class Solution904 {
    public int totalFruit(int[] fruits) {
        int l=0,r=0,max=0;
        Map<Integer,Integer> map= new HashMap<>();
        while(r<fruits.length){
            if (map.containsKey(fruits[r])){
                map.put(fruits[r],map.get(fruits[r])+1);
            }
            else{
                map.put(fruits[r],1);
            }
            if (map.size()>2){
                    map.put(fruits[l],map.get(fruits[l])-1);
                    if (map.get(fruits[l])==0){
                        map.remove(fruits[l]);
                    }
                    l++;
            }
            else{
                max=Math.max(max,r-l+1);
            }
            r++;
        }
    return max;
    }
}

public class SL_TP_Med_904_Fruit_Into_Baskets {
    public static void main(String[] args) {
        int[]fruits = {1,2,3,2,2};
        System.out.println(new Solution904().totalFruit(fruits));

    }
}

/* brute force approach --
*
* class Solution904 {
    public int totalFruit(int[] fruits) {
        if(fruits.length==1){
            return 1;
        }
        int max=0;

        for(int i=0;i<fruits.length;i++){
            Set<Integer> set= new HashSet<>();
            for(int j=i;j<fruits.length;j++){
                set.add(fruits[j]);
                if(set.size()<=2){
                    max= Math.max(max,j-i+1);
                }
                else {
                    break;
                }
            }
        }
    return max;
    }
}
*/

/*
* another possible answer
*
*
class Solution {
    public int totalFruit(int[] fruits) {
        int l=0,r=0,max=0;
        Map<Integer,Integer> map= new HashMap<>();
        while(r<fruits.length){
            if (map.containsKey(fruits[r])){
                map.put(fruits[r],map.get(fruits[r])+1);
            }
            else{
                map.put(fruits[r],1);
            }
            if (map.size()>2){
                    map.put(fruits[l],map.get(fruits[l])-1);
                    if (map.get(fruits[l])==0){
                        map.remove(fruits[l]);
                    }
                    l++;
            }
            else{
                max=Math.max(max,r-l+1);
            }
            r++;
        }
    return max;
    }
}
*/