
class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {

        int n = nums.length;

        // Prefix sums
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        // Find the next strictly greater element to the right.
        int[] nextGreater = new int[n];
        int[] stack = new int[n];
        int top = -1;

        for (int i = n - 1; i >= 0; i--) {

            while (top >= 0 && nums[stack[top]] <= nums[i]) {
                top--;
            }

            nextGreater[i] = (top == -1) ? n : stack[top];

            stack[++top] = i;
        }

        // Binary lifting tables
        int LOG = 1;

        while ((1 << LOG) <= n) {
            LOG++;
        }

        int[][] jump = new int[LOG][n];
        long[][] cost = new long[LOG][n];

        // Level 0: one block
        for (int i = 0; i < n; i++) {

            jump[0][i] = nextGreater[i];

            int end = nextGreater[i];

            cost[0][i] =
                (long) nums[i] * (end - i)
                - (prefix[end] - prefix[i]);
        }

        // Build higher levels
        for (int p = 1; p < LOG; p++) {

            for (int i = 0; i < n; i++) {

                int mid = jump[p - 1][i];

                if (mid < n) {

                    jump[p][i] = jump[p - 1][mid];

                    cost[p][i] =
                        cost[p - 1][i] + cost[p - 1][mid];

                } else {
                    jump[p][i] = n;
                    cost[p][i] = cost[p - 1][i];
                }
            }
        }

        long answer = 0;

        // Find the smallest valid left boundary for every right boundary.
        for (int right = 0; right < n; right++) {

            int low = 0;
            int high = right;

            while (low < high) {

                int mid = low + (high - low) / 2;

                if (getCost(mid, right, nums, prefix,
                            jump, cost, LOG) <= k) {
                    high = mid;
                } else {
                    low = mid + 1;
                }
            }

            answer += right - low + 1;
        }

        return answer;
    }

    private long getCost(
        int left,
        int right,
        int[] nums,
        long[] prefix,
        int[][] jump,
        long[][] cost,
        int LOG
    ) {

        long total = 0;
        int current = left;

        // Skip complete blocks using binary lifting.
        for (int p = LOG - 1; p >= 0; p--) {

            int next = jump[p][current];

            if (next <= right) {

                total += cost[p][current];
                current = next;
            }
        }

        // Calculate the remaining partial block.
        total += (long) nums[current] * (right - current + 1)
                 - (prefix[right + 1] - prefix[current]);

        return total;
    }
}
