package Hashmap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution811 {
    public List<String> subdomainVisits(String[] cpdomains) {
        List<String> subdomain= new ArrayList<>();
        Map<String,Integer> map= new HashMap<>();
        for (String cpdomain : cpdomains) {
            int num = 0;
            for (int j = 0; j < cpdomain.length(); j++) {
                char ch = cpdomain.charAt(j);
                if (ch != ' ') {
                    if (('a' - ch) >= 40 && ch != '.') num = num * 10 + Integer.parseInt(String.valueOf(ch));
                    if (j != 0 && (cpdomain.charAt(j - 1) == ' ' || cpdomain.charAt(j - 1) == '.')) {
                        map.put(cpdomain.substring(j), map.getOrDefault(cpdomain.substring(j), 0) + num);
                    }
                }
            }
        }

        for (var i : map.entrySet()) {
            subdomain.add(i.getValue()+" "+i.getKey());
        }

        return subdomain;

    }
}
public class HashMap_Med_811_Subdomain_Visit_Count {
    public static void main(String[] args) {
        String[]cpdomains = {"900 google.mail.com", "50 yahoo.com", "1 intel.mail.com", "5 wiki.org"};
        System.out.println(new Solution811().subdomainVisits(cpdomains));

    }
}
