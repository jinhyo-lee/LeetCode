public class Solution {

    public boolean uniqueOccurrences(int[] arr) {
        int[] cnt = new int[2001];
        for (int i : arr) cnt[i + 1000]++;

        boolean[] visit = new boolean[arr.length + 1];
        for (int i : cnt) {
            if (i > 0) {
                if (visit[i]) return false;
                visit[i] = true;
            }
        }

        return true;
    }

}
