package Binary_Search;
/**
 * Forward declaration of guess API.
 * @param // number   your guess
 * return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

class Solution374 {
    public int guessNumber(int n,int pick) {
        int low=1;
        while(true){
            int mid= low+((n-low)/2);
            if(guess(mid,pick)==0)return mid;
            else if(guess(mid,pick)==-1){
                n=mid-1;
            }
            else low=mid+1;

        }


    }
    public int guess(int a,int pick){
        if (a>pick)return -1;
        else if (a<pick) return 1;
        return 0;
    }
}

public class BS_374_Guess_Number_Higher_or_Lower {
    public static void main(String[] args) {
        System.out.println(new Solution374().guessNumber(10,5));

    }
}
