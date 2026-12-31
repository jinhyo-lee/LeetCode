public class Solution {

    public int oddCells(int m, int n, int[][] indices) {
        boolean[] row = new boolean[m], col = new boolean[n];
        int r = 0, c = 0;
        for (int[] i : indices) {
            r += (row[i[0]] ^= true) ? 1 : -1;
            c += (col[i[1]] ^= true) ? 1 : -1;
        }

        return r * (n - c) + (m - r) * c;
    }

}
