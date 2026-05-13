package Strings;

import java.util.ArrayList;
import java.util.List;

class Solution1447 {
    public List<String> simplifiedFractions(int n) {
        List<String> list= new ArrayList<>();
        List<List<Integer>> list1= new ArrayList<>();
        for(int i=1;i<n;i++){
            for(int j=i+1;j<=n;j++){
                if(!(i%2==0 && j%2==0)){
                    List<Integer> list2= new ArrayList<>();
                    list2.add(i);
                    list2.add(j);
                    list1.add(list2);

                }
            }
        }

        System.out.println(list1);
        int a=0,b=0;
        for (int i = 0; i < list1.size(); i++) {
            boolean is_it=true;
            a=list1.get(i).getFirst();
            b=list1.get(i).getLast();

            System.out.println("a is "+a+" and b is "+b+" as itr "+i);
            for (int j = 1; j <= b; j++) {
                if (a%j==0 && b%j==0 && j!=1){
                    is_it=false;
                    break;
                }
            }
            if (is_it)list.add(a+"/"+b);

        }
        return list;

    }
}
public class Strings_Med_1447_Simplified_Fractions {
    public static void main(String[] args) {
        System.out.println(new Solution1447().simplifiedFractions(21));

    }
}


/*
* import java.util.*;

class Solution {
    public List<String> simplifiedFractions(int n) {
        List<String> res = new ArrayList<>();

        for (int den = 2; den <= n; den++) {
            for (int num = 1; num < den; num++) {
                if (gcd(num, den) == 1) {
                    res.add(num + "/" + den);
                }
            }
        }
        return res;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}*/