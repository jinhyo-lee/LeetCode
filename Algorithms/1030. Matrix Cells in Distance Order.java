public class Solution {

    public int[][] allCellsDistOrder(int rows, int cols, int rCenter, int cCenter) {
        int[] arr = new int[Math.max(rCenter, rows - 1 - rCenter) + Math.max(cCenter, cols - 1 - cCenter) + 2];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++) arr[Math.abs(i - rCenter) + Math.abs(j - cCenter) + 1]++;

        for (int i = 1; i < arr.length; i++) arr[i] += arr[i - 1];

        int[][] mat = new int[rows * cols][2];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++) mat[arr[Math.abs(i - rCenter) + Math.abs(j - cCenter)]++] = new int[]{i, j};

        return mat;
    }

}
