package String;

import java.util.Arrays;

public class LC14_LongestCommonPrefix {
    public static void main(String[] args) {
        String[] strs = { "flower", "flow", "flight" };
        Solution14 sol = new Solution14();
        System.out.println(sol.longestCommonPrefix(strs));
    }
}

class Solution14 {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String pre = strs[0];
        for (int i = 1; i < strs.length; i++) {
            for (int j = 0; j < pre.length(); j++) {
                if (pre.charAt(j) != strs[i].charAt(j)) {
                    pre = pre.substring(0, j);
                }
            }
        }
        return pre;
    }
}