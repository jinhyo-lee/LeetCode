public class Solution {

    public boolean canThreePartsEqualSum(int[] arr) {
        int sum = 0;
        for (int i : arr) sum += i;
        if (sum % 3 != 0) return false;

        int n = sum / 3, cur = 0, cnt = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            if ((cur += arr[i]) == n) {
                cur = 0;
                if (++cnt == 2) return true;
            }
        }

        return false;
    }

}
