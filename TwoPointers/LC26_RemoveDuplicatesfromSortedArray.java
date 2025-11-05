package TwoPointers;

public class LC26_RemoveDuplicatesfromSortedArray {
    public static void main(String args[]) {
        int[] nums = { 0, 0, 1, 1, 2, 3, 3, 4 };
        solution26 sol = new solution26();

        System.out.println(sol.removeDuplicates(nums));
    }
}

class solution26 {
    public int removeDuplicates(int[] nums) {
        int slow = 0;
        int count = 1;
        int mark = nums[0];

        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != mark) {
                nums[++slow] = nums[fast];
                mark = nums[fast];
                count++;
            }
        }

        for (int n = 0; n < nums.length; n++) {
            System.out.print(nums[n] + " ");
        }
        System.out.print("\nCount is: ");
        return count;
    }
}
