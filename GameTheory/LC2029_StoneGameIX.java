package GameTheory;

public class LC2029_StoneGameIX {
    public static void main(String args[]) {
        int[] stones = { 2, 1 };
        Solution2029 sol = new Solution2029();
        System.out.println(sol.stoneGameIX(stones));
    }
}

class Solution2029 {
    public boolean stoneGameIX(int[] stones) {
        int c0 = 0, c1 = 0, c2 = 0;
        for (int i : stones) {
            int num = i % 3;
            if (num == 0) {
                c0++;
            } else if (num == 1) {
                c1++;
            } else {
                c2++;
            }
        }

        if (c0 % 2 == 0) {
            return c1 >= 1 && c2 >= 1;
        } else {
            return Math.abs(c1 - c2) > 2;
        }
    }
}
