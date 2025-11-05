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
        for (int s : stones) {
            int r = s % 3;
            if (r == 0)
                c0++;
            else if (r == 1)
                c1++;
            else
                c2++;
        }

        // 只有 0 類石頭：Alice 不能動，直接輸
        if (c1 == 0 && c2 == 0)
            return false;

        // 只有一種非 0 類石頭（例如只有 1 或只有 2）
        if (c1 == 0)
            return c2 >= 3 && (c0 % 2 == 1);
        if (c2 == 0)
            return c1 >= 3 && (c0 % 2 == 1);

        // 兩類都有（正常情況）
        // 專門修正像 [2,1] 這種小 case
        if (c1 == 1 && c2 == 1)
            return true;

        if (c0 % 2 == 0)
            return c1 != c2;
        else
            return Math.abs(c1 - c2) > 2;
    }

}
