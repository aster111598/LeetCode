package TwoPointers;

public class LC125_ValidPalindrome {
    public static void main(String args[]) {
        String s = new String();
        Solution125 sol = new Solution125();

        System.out.println(sol.isPalindromeTwoPointers(s));
    }
}

class Solution125 {
    public boolean isPalindromeTwoPointers(String s) {
        int leftP = 0, rightP = s.length() - 1;
        // 如果 left 和 right 相等且沒結束（奇數情況），left > right 代表偶數情況也結束

        while (leftP < rightP) {
            // Skip non-letter or digit
            while (leftP < rightP && !Character.isLetterOrDigit(s.charAt(leftP))) {
                leftP++;
            }
            while (leftP < rightP && !Character.isLetterOrDigit(s.charAt(rightP))) {
                rightP--;
            }

            if (Character.toLowerCase(s.charAt(leftP)) != Character.toLowerCase(s.charAt(rightP))) {
                return false;
            }
            leftP++;
            rightP--;
        }

        return true;
    }
}
