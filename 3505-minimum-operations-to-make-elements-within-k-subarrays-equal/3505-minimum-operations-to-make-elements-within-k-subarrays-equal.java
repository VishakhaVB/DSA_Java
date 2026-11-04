
import java.util.*;

class Solution {
    TreeMap<Integer, Integer> left = new TreeMap<>();
    TreeMap<Integer, Integer> right = new TreeMap<>();

    long sumLeft = 0, sumRight = 0;
    int sizeLeft = 0, sizeRight = 0;
    int target;

    void addLeft(int v) {
        left.put(v, left.getOrDefault(v, 0) + 1);
        sumLeft += v;
        sizeLeft++;
    }

    void addRight(int v) {
        right.put(v, right.getOrDefault(v, 0) + 1);
        sumRight += v;
        sizeRight++;
    }

    void removeValue(TreeMap<Integer, Integer> map, int v) {
        int count = map.get(v);
        if (count == 1) map.remove(v);
        else map.put(v, count - 1);
    }

    void removeLeft(int v) {
        removeValue(left, v);
        sumLeft -= v;
        sizeLeft--;
    }

    void removeRight(int v) {
        removeValue(right, v);
        sumRight -= v;
        sizeRight--;
    }

    void balance() {
        while (sizeLeft > target) {
            int v = left.lastKey();
            removeLeft(v);
            addRight(v);
        }

        while (sizeLeft < target && !right.isEmpty()) {
            int v = right.firstKey();
            removeRight(v);
            addLeft(v);
        }
    }

    void add(int v) {
        if (left.isEmpty() || v <= left.lastKey())
            addLeft(v);
        else
            addRight(v);

        balance();
    }

    void remove(int v) {
        if (left.containsKey(v))
            removeLeft(v);
        else
            removeRight(v);

        balance();
    }

    long getCost() {
        int median = left.lastKey();

        return (long) median * sizeLeft - sumLeft
             + sumRight - (long) median * sizeRight;
    }

    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        int windows = n - x + 1;

        target = (x + 1) / 2;

        long[] cost = new long[windows];

        for (int i = 0; i < x; i++)
            add(nums[i]);

        cost[0] = getCost();

        for (int i = 1; i < windows; i++) {
            remove(nums[i - 1]);
            add(nums[i + x - 1]);
            cost[i] = getCost();
        }

        long INF = Long.MAX_VALUE / 4;
        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        for (int count = 1; count <= k; count++) {
            Arrays.fill(curr, INF);

            for (int i = 1; i <= n; i++) {
                curr[i] = curr[i - 1];

                if (i >= x && prev[i - x] != INF) {
                    curr[i] = Math.min(
                        curr[i],
                        prev[i - x] + cost[i - x]
                    );
                }
            }

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return prev[n];
    }
}