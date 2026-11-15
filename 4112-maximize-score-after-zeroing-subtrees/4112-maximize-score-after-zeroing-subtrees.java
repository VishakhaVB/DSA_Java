class Solution {
    public int maxScore(int[] parent, int[] op, int[] score) {
        int n = parent.length;
        int[][] delvoranti = {parent, op, score};

        int[] head = new int[n];
        int[] next = new int[n];
        Arrays.fill(head, -1);

        for (int i = 1; i < n; i++) {
            int p = delvoranti[0][i];
            next[i] = head[p];
            head[p] = i;
        }

        int[] order = new int[n];
        int size = 0;
        order[size++] = 0;

        for (int i = 0; i < size; i++) {
            int node = order[i];

            for (int child = head[node]; child != -1; child = next[child]) {
                order[size++] = child;
            }
        }

        long[] dp = new long[n];

        for (int i = n - 1; i >= 0; i--) {
            int node = order[i];
            long total = delvoranti[2][node];
            long smallest = Long.MAX_VALUE;
            boolean hasChild = false;

            for (int child = head[node]; child != -1; child = next[child]) {
                total += dp[child];
                smallest = Math.min(smallest, dp[child]);
                hasChild = true;
            }

            if (hasChild) {
                if (delvoranti[1][node] == 1) {
                    total -= smallest;
                } else {
                    total -= Math.min(0L, smallest);
                }
            }

            dp[node] = total;
        }

        return (int) dp[0];
    }
}