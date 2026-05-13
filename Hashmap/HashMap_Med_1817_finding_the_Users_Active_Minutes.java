package Hashmap;

import java.util.*;

class Solution1817 {
    public int[] findingUsersActiveMinutes(int[][] logs, int k) {
        int[]ans= new int[k];
        Arrays.sort(logs, (a, b) ->
                a[0] == b[0] ? Integer.compare(a[1], b[1])
                        : Integer.compare(a[0], b[0])
        );
        for (int[] log : logs) {
            for (int i : log) {
                System.out.print(i + " ");
            }
            System.out.println();

        }

        Map<Integer,Integer>map= new HashMap<>();
        Map<Integer,Integer>set= new HashMap<>();
        for(int i=0;i<logs.length;i++){
            if(map.containsKey(logs[i][0])){
                if(map.get(logs[i][0])!=logs[i][1]){
                    map.put(logs[i][0],logs[i][1]);
                    set.put(logs[i][0],set.getOrDefault(logs[i][0],0)+1);
                }
            }
            else{
                map.put(logs[i][0],logs[i][1]);
                set.put(logs[i][0],set.getOrDefault(logs[i][0],0)+1);
            }
        }
        System.out.println(set);

        for(var i: set.entrySet()){
            ans[i.getValue()-1]+=1;
        }
        return ans;

    }
}
public class HashMap_Med_1817_finding_the_Users_Active_Minutes {
    public static void main(String[] args) {
         int[][]logs = {{0,5},{1,2},{0,2},{0,5},{1,3}};
         int k=5;


         int[]arr= new Solution1817().findingUsersActiveMinutes(logs,k);
        for (int log : arr) {
            System.out.print(log+" ");
        }

    }
}


//optimal solution

/*
*
* class Solution {
    public int[] findingUsersActiveMinutes(int[][] logs, int k) {

        Map<Integer, Set<Integer>> map = new HashMap<>();

        for (int[] log : logs) {
            int user = log[0];
            int minute = log[1];

            map.computeIfAbsent(user, x -> new HashSet<>()).add(minute);
        }

        int[] ans = new int[k];

        for (Set<Integer> minutes : map.values()) {
            int uam = minutes.size();
            if (uam <= k) {
                ans[uam - 1]++;
            }
        }

        return ans;
    }
}
*/