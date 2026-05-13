package Strings;
/*Given a valid (IPv4) IP address, return a defanged version of that IP address.

A defanged IP address replaces every period "." with "[.]".

I did it on my own*/

class Solution1108 {
    public String defangIPaddr(String address) {
        return address.replace(".","[.]");
    }
}
public class Strings_1108_Defanging_an_IP_Address {
    public static void main(String[] args) {
        String str= "1.1.1.1";
        Solution1108 sol= new Solution1108();
        System.out.println(sol.defangIPaddr(str));

    }
}
