package Hashmap;

import java.util.HashMap;
import java.util.Map;

class Solution3271 {
    public String stringHash(String s, int k) {
        String result="";
        int sum=0;
        Map<Integer,Character> map= new HashMap<>();
        int index=0,len=0;
        for(char i='a';i<='z';i++){
            map.put(index++,i);
        }
        for(int i=1;i<=s.length();i++){
            char ch= s.charAt(i-1);
            sum+=ch-'a';
            len++;
            System.out.println("at itr "+i+" sum is "+sum);
            if(len==k){
                result+=map.get(sum%26);
                sum=0;
                System.out.println("sum got zero at iteration "+i);
                len=0;
            }
        }
        return result;

    }
}
public class HashMap_Med_3271_Hash_Divided_Strings {
    public static void main(String[] args) {
        String  s = "mxz";
        int k = 3;
        System.out.println(new Solution3271().stringHash(s,k));

    }
}
