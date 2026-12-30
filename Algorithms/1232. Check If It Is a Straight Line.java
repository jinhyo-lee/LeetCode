public class Solution {

    public boolean checkStraightLine(int[][] coordinates) {
        int x = coordinates[0][0], y = coordinates[0][1], dx = coordinates[1][0] - x, dy = coordinates[1][1] - y;
        for (int i = 2; i < coordinates.length; i++)
            if ((coordinates[i][0] - x) * dy != (coordinates[i][1] - y) * dx) return false;

        return true;
    }

}
