package Arrays;
class Solution860 {
    public boolean lemonadeChange(int[] bills) {
        int credit_5=0,credit_10=0;
        for(int i:bills){
            if(i==5)credit_5++;
            else if(i-5> ((credit_5*5)+(credit_10*10))) return false;
            else {
                if(i>10){
                    if(credit_10>0){
                        credit_10--;
                        credit_5--;
                    }
                    else credit_5-=3;
                }
                else if(i==10){
                    credit_5--;
                    credit_10++;

                }
            }
            if(credit_10<0|| credit_5<0)return false;
        }
        return true;
    }
}
public class Array_860_Lemonade_Change {
    public static void main(String[] args) {
        int[]bills= {5,5,10,20,5,5,5,5,5,5,5,5,5,10,5,5,20,5,20,5};
        System.out.println(new Solution860().lemonadeChange(bills));

    }
}
