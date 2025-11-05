package BinarySearch;

public class LC704_BinarySearch {
    public static void main(String[] args) {
        // [-1,0,3,5,9,12] 9 return 4
        // [-1,0,3,5,9,12] 2 return -1
        int[] arrs;
        Solution704 sol = new Solution704();
        arrs = new int[] { -1, 0, 3, 5, 9, 12 };
        int target = 9;

        int ans;
        ans = sol.search(arrs, target);

        System.out.println(ans);
    }
}

class Solution704 {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) { // 包含單元素情況
            int mid = left + ((right - left) >> 1); // 防溢位的 mid
            int x = nums[mid];

            if (x == target)
                return mid;
            if (x < target)
                left = mid + 1; // 往右半邊
            else
                right = mid - 1; // 往左半邊
        }
        return -1;
    }
}