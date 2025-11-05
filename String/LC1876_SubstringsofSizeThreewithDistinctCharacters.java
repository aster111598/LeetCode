package String;

//String的滑動視窗
public class LC1876_SubstringsofSizeThreewithDistinctCharacters {
    public static void main(String args[]) {
        String s = "xyzzaz";
        Solution1876 sol = new Solution1876();
        sol.countGoodSubstrings(s);
    }
}

class Solution1876 {
    int left = 0, right = 1;

    public int countGoodSubstrings(String s) {
        int count = 0;
        for (int i = 0; i < s.length() - 2; i++) {
            char a = s.charAt(i);
            char b = s.charAt(i + 1);
            char c = s.charAt(i + 2);
            if (a != b && b != c && a != c) {
                count++;
            }
        }
        return count;
    }
}