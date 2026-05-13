package Sliding_Window_and_two_pointers;
/*A teacher is writing a test with n true/false questions, with 'T' denoting true and 'F' denoting false. He wants to confuse the students by maximizing the number of consecutive questions with the same answer (multiple trues or multiple falses in a row).

You are given a string answerKey, where answerKey[i] is the original answer to the ith question. In addition, you are given an integer k, the maximum number of times you may perform the following operation:

Change the answer key for any question to 'T' or 'F' (i.e., set answerKey[i] to 'T' or 'F').
Return the maximum number of consecutive 'T's or 'F's in the answer key after performing the operation at most k times.

 Did it using chatGPT*/

class Solution2024 {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        return Math.max(maxWindow(answerKey, k, 'T'),
                maxWindow(answerKey, k, 'F'));
    }

    private int maxWindow(String s, int k, char target) {
        int l = 0, maxLen = 0, diff = 0;
        for (int r = 0; r < s.length(); r++) {
            if (s.charAt(r) != target) {
                diff++;
            }
            while (diff > k) {
                if (s.charAt(l) != target) {
                    diff--;
                }
                l++;
            }
            maxLen = Math.max(maxLen, r - l + 1);
        }
        return maxLen;
    }
}

public class SL_TP_Med_2024_Maximize_the_Confusion_of_an_Exam {
    public static void main(String[] args) {
        String answerKey = "FFFTTFTTFT";
        int  k = 3;
        System.out.println(new Solution2024().maxConsecutiveAnswers(answerKey,k));

    }
}


