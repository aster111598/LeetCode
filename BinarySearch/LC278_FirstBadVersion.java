package BinarySearch;

public class LC278_FirstBadVersion {
    public static void main(String[] args) {
        int n = 5;
        Solution278 sol = new Solution278();
        System.out.println(sol.firstBadVersion(n));
    }
}

class Solution278 {
    public boolean isBadVersion(int version) {
        int bad = 4;
        if (version >= bad) {
            return true;
        } else {
            return false;
        }
    }

    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;
        int mid = left + (right - left) / 2;

        while (left < right) {
            // find bad version, but not sure it is first or not.
            if (isBadVersion(mid)) {
                // find first bad version.
                if (!isBadVersion(mid - 1)) {
                    return mid;
                }
                right = mid - 1;
                mid = left + (right - left) / 2;
            } else {
                left = mid + 1;
                mid = left + (right - left) / 2;
            }
        }

        return mid;
    }
}
