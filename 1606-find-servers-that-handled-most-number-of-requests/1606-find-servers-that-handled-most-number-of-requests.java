
import java.util.*;

class Solution {
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {

        TreeSet<Integer> available = new TreeSet<>();

        // Initially, all servers are available.
        for (int i = 0; i < k; i++) {
            available.add(i);
        }

        // Stores {finishTime, serverId}.
        PriorityQueue<int[]> busy = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        int[] count = new int[k];
        int max = 0;

        for (int i = 0; i < arrival.length; i++) {

            // Release servers whose requests have finished.
            while (!busy.isEmpty() && busy.peek()[0] <= arrival[i]) {
                int[] server = busy.poll();
                available.add(server[1]);
            }

            if (available.isEmpty()) {
                continue;
            }

            // Find the next available server starting from i % k.
            int preferred = i % k;
            Integer server = available.ceiling(preferred);

            // Wrap around if necessary.
            if (server == null) {
                server = available.first();
            }

            available.remove(server);

            // Assign the request.
            count[server]++;
            max = Math.max(max, count[server]);

            int finishTime = arrival[i] + load[i];

            busy.offer(new int[]{finishTime, server});
        }

        // Collect all servers with the maximum request count.
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            if (count[i] == max) {
                result.add(i);
            }
        }

        return result;
    }
}
