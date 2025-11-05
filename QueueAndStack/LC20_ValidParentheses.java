package QueueAndStack;

import java.util.Stack;

public class LC20_ValidParentheses {
    public static void main(String[] args) {
        String testBrackets = "()]";
        Solution20 sol = new Solution20();
        if (sol.isValid(testBrackets)) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}

class Solution20 {
    public boolean isValid(String s) {
        // 條件:
        // 1. 左括號推入stack，遇到右括號則pop top檢查是不是一對
        // 2. stack要為空才行

        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            }
            // 遇到右括號，且有可能stack已經空了要return false
            else {
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();
                if ((ch == ')' && top != '(') || (ch == ']' && top != '[') || (ch == '}' && top != '{')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
