import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution {

    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        List<List<Integer>> lists = new ArrayList<>();
        Arrays.sort(arr);

        for (int i = 1, min = Integer.MAX_VALUE; i < arr.length; i++) {
            int diff = arr[i] - arr[i - 1];
            if (diff < min) {
                min = diff;
                lists.clear();
            }
            if (diff == min) lists.add(Arrays.asList(arr[i - 1], arr[i]));
        }

        return lists;
    }

}
