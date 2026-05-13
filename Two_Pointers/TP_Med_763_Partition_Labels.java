package Two_Pointers;
// OMO
import java.util.*;

class Solution763 {
    public List<Integer> partitionLabels(String s) {
        List<Integer> list= new ArrayList<>();
        Map<Character,Integer> map= new HashMap<>();
        Set<Character> set= new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int l=0,r=0,match=0;
        while(r<s.length()){
            char ch= s.charAt(r);
            set.add(ch);
            map.put(ch,map.get(ch)-1);
            if(map.get(ch)==0) match++;
            if(match==set.size()){
                list.add(r-l+1);
                match=0;
                set.clear();
                l=r+1;
            }
            r++;
        }
        return list;

    }
}
public class TP_Med_763_Partition_Labels {
    public static void main(String[] args) {
       String s = "ababcbacadefegdehijhklij";
        System.out.println(new Solution763().partitionLabels(s));
    }
}

/* Better solution

class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> res = new ArrayList<>();
        int[] last = new int[26];

        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        int end = 0, start = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                res.add(end - start + 1);
                start = i + 1;
            }
        }
        return res;
    }
}


Dry run

let’s dry run the optimized greedy version step by step using an example from LeetCode 763:

👉 s = "ababcbacadefegdehijhklij"

🔹 Step 1: Compute the last occurrence of each character

We build an array last[26] where
last[c - 'a'] = last index where that character appears in the string.

Character	Last Index
a	8
b	5
c	7
d	14
e	15
f	11
g	13
h	19
i	22
j	23
k	20
l	21

(others are unused)

🔹 Step 2: Traverse string to form partitions

We’ll maintain:

start: start index of the current partition

end: farthest index this partition must reach (max of all last occurrences seen so far)

We loop from i = 0 → n-1:

i	char	last[c]	end	Action
0	a	8	8	end = max(0,8)=8
1	b	5	8	end = max(8,5)=8
2	a	8	8	end = 8
3	b	5	8	end = 8
4	c	7	8	end = 8
5	b	5	8	end = 8
6	a	8	8	end = 8
7	c	7	8	end = 8
8	a	8	8	i == end → partition ends → size = 8 - 0 + 1 = 9

✅ Partition 1 = "ababcbaca"

Now start next partition:

start = 9

Continue...

i	char	last[c]	end	Action
9	d	14	14	end = 14
10	e	15	15	end = 15
11	f	11	15	end = 15
12	e	15	15	end = 15
13	g	13	15	end = 15
14	d	14	15	end = 15
15	e	15	15	i == end → partition ends → size = 15 - 9 + 1 = 7

✅ Partition 2 = "defegde"

Next:

start = 16

i	char	last[c]	end	Action
16	h	19	19	end = 19
17	i	22	22	end = 22
18	j	23	23	end = 23
19	h	19	23	end = 23
20	k	20	23	end = 23
21	l	21	23	end = 23
22	i	22	23	end = 23
23	j	23	23	i == end → partition ends → size = 23 - 16 + 1 = 8

✅ Partition 3 = "hijhklij"

✅ Final Output

[9, 7, 8]

🧠 Intuition Recap

Each partition stretches until the last occurrence of every character it contains.

Whenever i == end, it means all characters in this segment are completely contained — no overlaps with future partitions.

So this greedy approach guarantees maximum number of partitions, each as small as possible.
 */