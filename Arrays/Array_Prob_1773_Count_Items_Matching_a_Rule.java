package Arrays;
/*You are given an array items, where each items[i] = [typei, colori, namei] describes the type, color, and name of the ith item. You are also given a rule represented by two strings, ruleKey and ruleValue.

The ith item is said to match the rule if one of the following is true:

ruleKey == "type" and ruleValue == typei.
ruleKey == "color" and ruleValue == colori.
ruleKey == "name" and ruleValue == namei.
Return the number of items that match the given rule.

I did it on my own
*/
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class Solution1773 {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int ans=0;
        for (List<String> item : items) {
            for (int j = 0; j < item.size(); j++) {
                if ((Objects.equals(ruleKey, "type") && j == 0 && ruleValue.equals(item.get(j))) ||
                        (Objects.equals(ruleKey, "color") && j == 1 && ruleValue.equals(item.get(j))) ||
                        (Objects.equals(ruleKey, "name") && j == 2 && ruleValue.equals(item.get(j)))) {
                    ans++;
                }
            }
        }
        return ans;
   }
}

public class Array_Prob_1773_Count_Items_Matching_a_Rule {
    public static void main(String[] args) {
        List<List<String>>items = new ArrayList<>();
        items.add(new ArrayList<>());
        items.add(new ArrayList<>());
        items.add(new ArrayList<>());
        items.getFirst().add("phone");
        items.get(0).add("blue");
        items.get(0).add("pixel");
        items.get(1).add("computer");
        items.get(1).add("silver");
        items.get(1).add("lenovo");
        items.get(2).add("phone");
        items.get(2).add("gold");
        items.get(2).add("iphone");
        String ruleKey = "color", ruleValue = "silver";

        Solution1773 sol= new Solution1773();
        System.out.println(sol.countMatches(items,ruleKey,ruleValue));


    }
}
