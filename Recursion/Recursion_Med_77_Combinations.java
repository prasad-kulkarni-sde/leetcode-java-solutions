package Recursion;

import java.util.ArrayList;
import java.util.List;

class Solution77 {
    public void solve(List<List<Integer>> list, List<Integer>list1, int k, int index, int n){
        if(k==0){
            list.add(new ArrayList<>(list1));
            return;
        }

        for(int i=index;i<=n-k+1 ;i++){
            list1.add(i);
            solve(list,list1,k-1,i+1,n);
            list1.remove(list1.size()-1);
        }



    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> list= new ArrayList<>();
        List<Integer>list1= new ArrayList<>();

        solve(list,list1,k,1,n);
        return list;

    }
}
public class Recursion_Med_77_Combinations {
    public static void main(String[] args) {
        List<List<Integer>>list= new Solution77().combine(5,2);
        for (List<Integer> i :list) {
            for(int j : i) System.out.print(j+" ");
            System.out.println();
        }

    }
}
