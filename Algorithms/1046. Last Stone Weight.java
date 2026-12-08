import java.util.Comparator;
import java.util.PriorityQueue;

public class Solution {

    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        for (int i : stones) pq.offer(i);

        while (pq.size() > 1) {
            int a = pq.remove(), b = pq.remove();
            if (a != b) pq.offer(a - b);
        }

        return pq.isEmpty() ? 0 : pq.remove();
    }

}
