public class Solution {

    public int countCharacters(String[] words, String chars) {
        int[] src = new int[26];
        for (char c : chars.toCharArray()) src[c - 'a']++;

        int sum = 0;
        for (String s : words) if (s.length() <= chars.length() && canForm(s, src)) sum += s.length();

        return sum;
    }

    private boolean canForm(String s, int[] src) {
        int[] tgt = new int[26];
        for (char c : s.toCharArray()) if (++tgt[c - 'a'] > src[c - 'a']) return false;

        return true;
    }

}
