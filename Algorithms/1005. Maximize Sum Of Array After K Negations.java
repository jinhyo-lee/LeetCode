public class Solution {

    public int largestSumAfterKNegations(int[] nums, int k) {
        int[] arr = new int[201];
        int sum = 0;
        for (int i : nums) {
            arr[i + 100]++;
            sum += i;
        }

        for (int i = -100; i < 0 && k > 0; i++) {
            int cnt = arr[i + 100];
            if (cnt > 0) {
                int n = Math.min(k, cnt);
                sum += n * (-2 * i);
                arr[i + 100] -= n;
                arr[-i + 100] += n;
                k -= n;
            }
        }

        if ((k & 1) == 1) {
            for (int i = 0; i <= 100; i++) {
                if (arr[i + 100] > 0) {
                    sum -= 2 * i;
                    break;
                }
            }
        }

        return sum;
    }

    /*public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);

        int sum = 0, min = Integer.MAX_VALUE;
        for (int i : nums) {
            if (i < 0 && k > 0) {
                i = -i;
                k--;
            }
            sum += i;
            min = Math.min(min, i);
        }

        return (k & 1) == 1 ? sum - 2 * min : sum;
    }*/

}
