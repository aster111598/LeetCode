package Array;

public class LC56_MergeIntervals {
    public static void main(String[] args) {
        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
        Solution56 sol = new Solution56();
        int[][] res = sol.merge(intervals);
        for (int i = 0; i < res.length; i++) {
            System.out.println(res[i][0] + " " + res[i][1]);
        }
    }
}


class Solution56 {
    public int[][] merge(int[][] intervals) {
     return intervals;
    }
}
