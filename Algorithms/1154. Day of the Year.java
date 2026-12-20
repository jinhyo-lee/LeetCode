public class Solution {

    public int dayOfYear(String date) {
        int[] arr = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int y = Integer.parseInt(date, 0, 4, 10), m = Integer.parseInt(date, 5, 7, 10), d = Integer.parseInt(date, 8, 10, 10), sum = d;
        for (int i = 0; i < m - 1; i++) sum += arr[i];

        return m > 2 && ((y % 4 == 0 && y % 100 != 0) || y % 400 == 0) ? sum + 1 : sum;
    }

}
