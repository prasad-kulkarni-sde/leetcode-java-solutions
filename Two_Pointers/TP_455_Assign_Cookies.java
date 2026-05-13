package Two_Pointers;
import java.util.Arrays;
// OMO
class Solution455 {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int count=0,l=0,r=0;
        while(l<g.length && r<s.length){
            if(g[l]<= s[r]) {
                count++;
                l++;
                r++;
            }
            else {r++;}
        }
        return count;
    }
}
public class TP_455_Assign_Cookies {
    public static void main(String[] args) {
        int[]g = {1,2,3}, s = {1,1};
        System.out.println(new Solution455().findContentChildren(g,s));
    }
}
