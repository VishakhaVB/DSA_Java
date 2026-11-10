class Solution {
    public long finishTime(int n, int[][] edges, int[] baseTime) {
        List<Integer>[] tree = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            tree[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            tree[edge[0]].add(edge[1]);
        }

        int[] order = new int[n];
        int[] stack = new int[n];
        int top = 0;
        int count = 0;

        stack[top++] = 0;

        while (top > 0) {
            int node = stack[--top];
            order[count++] = node;

            for (int child : tree[node]) {
                stack[top++] = child;
            }
        }

        long[] finish = new long[n];

        for (int i = count - 1; i >= 0; i--) {
            int node = order[i];

            if (tree[node].isEmpty()) {
                finish[node] = baseTime[node];
                continue;
            }

            long earliest = Long.MAX_VALUE;
            long latest = 0;

            for (int child : tree[node]) {
                earliest = Math.min(earliest, finish[child]);
                latest = Math.max(latest, finish[child]);
            }

            finish[node] = latest + (latest - earliest) + baseTime[node];
        }

        return finish[0];
    }
}