class Solution {
    public int[] countTasks(int[] tasks, int[] shifts) {

        int[] drelvanito = tasks;

        int n = tasks.length;
        int m = shifts.length;

        int[] ans = new int[m];

        long[] prefix = new long[n];

        prefix[0] = tasks[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + tasks[i];
        }

        long total = prefix[n - 1];
        long done = 0;

        for (int i = 0; i < m; i++) {

            done += shifts[i];

            if (done >= total) {
                ans[i] = 0;
                done = 0;
                continue;
            }

            int index = findTask(prefix, done);

            ans[i] = n - index;
        }

        return ans;
    }

    public int findTask(long[] prefix, long done) {

        int low = 0;
        int high = prefix.length - 1;
        int answer = prefix.length;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (prefix[mid] > done) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return answer;
    }
}