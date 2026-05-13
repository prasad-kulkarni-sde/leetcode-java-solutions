package Two_Pointers;
import java.util.Arrays;
// OMO
class Solution2410 {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        Arrays.sort(players);
        Arrays.sort(trainers);
        int count=0,l=0,r=0;
        while(l<players.length && r<trainers.length){
            if(players[l]<= trainers[r]) {
                count++;
                l++;
                r++;
            }
            else {r++;}
        }
        return count;
    }

}
public class TP_Med_2410_Maximum_Matching_of_Players_With_Trainers {
    public static void main(String[] args) {
      int []players = {4,7,9}, trainers = {8,2,5,8};
        System.out.println(new Solution2410().matchPlayersAndTrainers(players,trainers));
    }
}
