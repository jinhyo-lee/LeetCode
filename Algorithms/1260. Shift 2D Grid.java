import java.util.ArrayList;
import java.util.List;

public class Solution {

    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length, len = m * n, idx = (len - (k % len)) % len;
        List<List<Integer>> rows = new ArrayList<>(m);
        for (int i = 0; i < m; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                row.add(grid[idx / n][idx % n]);
                if (++idx == len) idx = 0;
            }
            rows.add(row);
        }

        return rows;
    }

}
