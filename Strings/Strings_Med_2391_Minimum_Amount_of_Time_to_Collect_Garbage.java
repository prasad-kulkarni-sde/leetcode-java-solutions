package Strings;
class Solution2391 {
    public int garbageCollection(String[] garbage, int[] travel) {
        int m=0;
        int p=0;
        int g=0;
        int sub_p=0;
        int sub_m=0;
        int sub_g=0;
        for(int i=0;i<garbage.length;i++){
            if(i!=0){
                sub_g+=travel[i-1];
                sub_m+=travel[i-1];
                sub_p+=travel[i-1];
                g+=travel[i-1];
                p+=travel[i-1];
                m+=travel[i-1];
            }
            System.out.println("for iteration "+i+" value of g,p,m is "+g+ ", "+p+", "+m );
            for(int j=0;j<garbage[i].length();j++){
                char ch= garbage[i].charAt(j);
                if(ch=='G'){
                    g++;
                    sub_g=0;
                }
                else if(ch=='M'){
                    m++;
                    sub_m=0;
                }
                else if(ch=='P'){
                    p++;
                    sub_p=0;
                }
            }
            if (i==garbage.length-1){
                p-=sub_p;
                g-=sub_g;
                m-=sub_m;
            }
            System.out.println("for iteration "+i+" after completion of j loop, value of g,p,m is "+g+ ", "+p+", "+m );
        }
        return (m+p+g);

    }
}
public class Strings_Med_2391_Minimum_Amount_of_Time_to_Collect_Garbage {
    public static void main(String[] args) {
        int[] travel = {2,4,3};
        String []garbage = {"G","P","GP","GG"};
        System.out.println(new Solution2391().garbageCollection(garbage,travel));

    }
}


/**Optimal Solution
 *
 * class Solution {
 *     public int garbageCollection(String[] garbage, int[] travel) {
 *         int m = 0, p = 0, g = 0;
 *         int lastM = 0, lastP = 0, lastG = 0;
 *
 *         for(int i = 0; i < garbage.length; i++){
 *             for(char ch : garbage[i].toCharArray()){
 *                 if(ch == 'G'){ g++; lastG = i; }
 *                 else if(ch == 'M'){ m++; lastM = i; }
 *                 else if(ch == 'P'){ p++; lastP = i; }
 *             }
 *         }
 *
 *         for(int i = 1; i < garbage.length; i++){
 *             if(i <= lastG) g += travel[i-1];
 *             if(i <= lastM) m += travel[i-1];
 *             if(i <= lastP) p += travel[i-1];
 *         }
 *
 *         return m + p + g;
 *     }
 * }*/