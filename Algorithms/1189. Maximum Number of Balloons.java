public class Solution {

    public int maxNumberOfBalloons(String text) {
        int[] arr = new int[26];
        for (int i = text.length() - 1; i >= 0; i--) arr[text.charAt(i) - 'a']++;

        int min = arr[1];
        min = Math.min(min, arr[0]);
        min = Math.min(min, arr[11] / 2);
        min = Math.min(min, arr[14] / 2);
        min = Math.min(min, arr[13]);

        return min;
    }

}
