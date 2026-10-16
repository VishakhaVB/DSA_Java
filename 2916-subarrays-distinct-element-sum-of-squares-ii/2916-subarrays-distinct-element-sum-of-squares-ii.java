class Solution {
    public int sumCounts(int[] nums) {
        int MOD = 1_000_000_007;
        int n = nums.length;

        long[] sum = new long[4 * n];
        long[] square = new long[4 * n];
        long[] lazy = new long[4 * n];

        long ans = 0;
        int[] last = new int[100001];

        for (int i = 0; i < n; i++) {
            int left = last[nums[i]];
            update(1, 0, n - 1, left, i, sum, square, lazy);
            last[nums[i]] = i + 1;

            ans = (ans + square[1]) % MOD;
        }

        return (int) ans;
    }

    private void update(int node, int start, int end, int l, int r,
                        long[] sum, long[] square, long[] lazy) {
        int MOD = 1_000_000_007;

        if (l > end || r < start) {
            return;
        }

        if (l <= start && end <= r) {
            apply(node, start, end, sum, square, lazy);
            return;
        }

        push(node, start, end, sum, square, lazy);

        int mid = (start + end) / 2;
        update(node * 2, start, mid, l, r, sum, square, lazy);
        update(node * 2 + 1, mid + 1, end, l, r, sum, square, lazy);

        sum[node] = (sum[node * 2] + sum[node * 2 + 1]) % MOD;
        square[node] = (square[node * 2] + square[node * 2 + 1]) % MOD;
    }

    private void apply(int node, int start, int end,
                       long[] sum, long[] square, long[] lazy) {
        int MOD = 1_000_000_007;
        long len = end - start + 1;
        long add = lazy[node] + 1;

        square[node] = (square[node] + 2 * sum[node] + len) % MOD;
        sum[node] = (sum[node] + len) % MOD;
        lazy[node] = add % MOD;
    }

    private void push(int node, int start, int end,
                      long[] sum, long[] square, long[] lazy) {
        if (lazy[node] == 0 || start == end) {
            return;
        }

        int mid = (start + end) / 2;
        applyAdd(node * 2, start, mid, sum, square, lazy, lazy[node]);
        applyAdd(node * 2 + 1, mid + 1, end, sum, square, lazy, lazy[node]);
        lazy[node] = 0;
    }

    private void applyAdd(int node, int start, int end,
                          long[] sum, long[] square, long[] lazy, long add) {
        int MOD = 1_000_000_007;
        long len = end - start + 1;

        square[node] = (square[node] + 2 * add % MOD * sum[node]
                + add * add % MOD * len) % MOD;
        sum[node] = (sum[node] + add * len) % MOD;
        lazy[node] = (lazy[node] + add) % MOD;
    }
}