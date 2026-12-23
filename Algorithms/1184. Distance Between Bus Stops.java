public class Solution {

    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        if (start > destination) {
            int tmp = start;
            start = destination;
            destination = tmp;
        }

        int total = 0, dist = 0;
        for (int i = 0; i < distance.length; total += distance[i++])
            if (i >= start && i < destination) dist += distance[i];

        return Math.min(dist, total - dist);
    }

}
