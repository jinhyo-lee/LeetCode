public class Solution {

    public int balancedStringSplit(String s) {
        int bal = 0, cnt = 0;
        for (char c : s.toCharArray()) if ((bal += c == 'R' ? 1 : -1) == 0) cnt++;

        return cnt;
    }

}
