package HashMap;

public class LC1_TwoSum {
    public static void main(String[] args) {
        int[] nums = { 3, 2, 4 };
        int target = 6;
        Solution1 sol = new Solution1();
        sol.twoSum(nums, target);
    }
}

class Solution1 {
    public int[] twoSum(int[] nums, int target) {
        int[] sol = new int[2];
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    System.out.println("[" + i + "," + j + "]");
                    sol[0] = i;
                    sol[1] = j;
                }
            }
        }
        return sol;
    }
}