package HashSet;

import java.util.HashSet;
import java.util.Set;

public class LC217_ContainsDuplicate {
    public static void main(String args[]) {
        int nums[] = { 1, 2, 3, 1 };
        Solution217 sol = new Solution217();
        sol.containsDuplicate(nums);
    }
}

class Solution217 {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.add(num)) {
                return true;
            }
        }
        return false;
    }
}
