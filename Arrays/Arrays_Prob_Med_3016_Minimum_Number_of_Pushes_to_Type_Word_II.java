package Arrays;

import java.util.ArrayList;
import java.util.List;

class Solution3016 {
    public int minimumPushes(String word) {
        int[] freq = new int[26];

        for (char c : word.toCharArray()) {
            freq[c - 'a']++;
        }

        List<Integer> list = new ArrayList<>();
        for (int f : freq) {
            if (f > 0) list.add(f);
        }

        list.sort((a, b) -> b - a);

        int total = 0;


        for (int i = 0; i < list.size(); i++) {
            int pushes = (i / 8) + 1;
            total += list.get(i) * pushes;
        }

        return total;
    }
}

public class Arrays_Prob_Med_3016_Minimum_Number_of_Pushes_to_Type_Word_II {
    public static void main(String[] args) {
        String word = "aabbccddeeffgghhiiiiii";
        System.out.println(new Solution3016().minimumPushes(word));

    }
}
