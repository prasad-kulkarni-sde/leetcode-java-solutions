package Recursion;

import java.util.ArrayList;
import java.util.List;


class Solution1415 {
    public void solve(int n, int k, StringBuilder sb, List<String> res){

        if(sb.length() == n){
            res.add(sb.toString());
            return;
        }
        for(char ch='a'; ch<='c'; ch++){

            if(!sb.isEmpty() && sb.charAt(sb.length()-1)==ch)
                continue;

            sb.append(ch);

            solve(n,k,sb,res);

            sb.deleteCharAt(sb.length()-1);

            if(res.size()==k) return;
        }
    }

    public String getHappyString(int n, int k) {

        List<String> res = new ArrayList<>();

        solve(n,k,new StringBuilder(),res);

        if(res.size()<k) return "";

        return res.get(k-1);
    }
}
public class Recursion_Med_1415_The_k_th_Lexicographical_String_of_All_Happy_Strings_of_Length_n {
    public static void main(String[] args) {

        System.out.println(new Solution1415().getHappyString(3,9));


    }
}


/*
 * class Solution {
 *     public String getHappyString(int n, int k) {
 *
 *         int total = 3 * (1 << (n - 1));
 *         if(k > total) return "";
 *
 *         StringBuilder res = new StringBuilder();
 *         char prev = '#';
 *
 *         for(int i = 0; i < n; i++) {
 *
 *             for(char ch = 'a'; ch <= 'c'; ch++) {
 *
 *                 if(ch == prev) continue;
 *
 *                 int count = 1 << (n - i - 1);
 *
 *                 if(k > count) {
 *                     k -= count;
 *                 }
 *                 else {
 *                     res.append(ch);
 *                     prev = ch;
 *                     break;
 *                 }
 *             }
 *         }
 *
 *         return res.toString();
 *     }
 * }*/