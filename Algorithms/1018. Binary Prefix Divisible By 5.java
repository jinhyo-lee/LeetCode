import java.util.ArrayList;
import java.util.List;

public class Solution {

    public List<Boolean> prefixesDivBy5(int[] nums) {
        List<Boolean> list = new ArrayList<>();
        int n = 0;
        for (int i : nums) list.add((n = ((n << 1) | i) % 5) == 0);

        return list;
    }

}
