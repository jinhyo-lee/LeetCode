public class Solution {

    public int numEquivDominoPairs(int[][] dominoes) {
        int[] arr = new int[100];
        int cnt = 0;
        for (int[] d : dominoes) cnt += arr[d[0] < d[1] ? d[0] * 10 + d[1] : d[1] * 10 + d[0]]++;


        return cnt;
    }

}
