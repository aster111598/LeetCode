package TwoPointers;

public class LC680_ValidPalindromeII {
    public static void main(String args[]) {
        String s = "aba";
        Solution680 sol = new Solution680();
        System.out.println(sol.validPalindrome(s));
    }

}

class Solution680 {
    public boolean validPalindrome(String s) {
        int left = 0, right = s.length() - 1, delLeft = 1, delRight = 1;
        boolean fLeft = true, fRight = true;
        while (left < right) {
            // if they are different, must be one side character need delete
            // but do not know which one.
            // solution 1 is try two direct.
            if (s.charAt(left) != s.charAt(right)) {
                left++;
                delLeft--;
            } else if (left < right) {
                left++;
                right--;
            }

            if (delLeft < 0) {
                fLeft = false;
            }

        }

        left = 0;
        right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                right--;
                delRight--;
            } else if (left < right) {
                left++;
                right--;
            }

            if (delRight < 0) {
                fRight = false;
            }

        }
        if (fLeft || fRight) {
            return true;
        }

        return false;
    }
}