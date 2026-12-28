public class Solution {

    public int minCostToMoveChips(int[] position) {
        int cnt = 0;
        for (int i : position) cnt += (i & 1);

        return Math.min(cnt, position.length - cnt);
    }

}
