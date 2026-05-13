package HashSet;

import java.util.*;

class Solution1233 {
    public List<String> removeSubfolders(String[] folder) {
        List<String>list= new ArrayList<>();
        Set<String> set = new HashSet<>(Arrays.asList(folder));
        for (String s : folder) {
            String result = "";
            boolean is_it = true;
            for (int j = 0; j < s.length(); j++) {
                char ch = s.charAt(j);
                result += ch;
                if (j != s.length() - 1 && set.contains(result) && s.charAt(j + 1) == '/') {
                    is_it = false;
                }
            }
            if (is_it) list.add(s);
        }
        return list;

    }
}
public class HashSet_Med_1233_Remove_Sub_Folders_from_the_Filesystem {
    public static void main(String[] args) {
        String [] folder = {"/a","/a/b","/c/d","/c/d/e","/c/f"};
        System.out.println(new Solution1233().removeSubfolders(folder));

    }
}
