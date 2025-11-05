package String;

import java.util.Arrays;

public class LC242_ValidAnagram {
    public static void main(String args[]) {
        Solution242 sol = new Solution242();

        String s = "anagram";
        String t = "nagarm";

        sol.isAnagram(s, t);
    }
}

class Solution242 {
    public boolean isAnagram(String s, String t) {
        s = sortString(s);
        t = sortString(t);
        if (s.equals(t)) {
            return true;
        } else {
            return false;
        }
    }

    public String sortString(String str) {
        char[] cStr = str.toCharArray();
        Arrays.sort(cStr);
        return new String(cStr);
    }
}
