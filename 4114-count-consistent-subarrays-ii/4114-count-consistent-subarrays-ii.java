class Solution {
    public long countConsistent(int[] nums) {
        int[] vornelqati = nums.clone();
        int n = vornelqati.length;

        int[] log = new int[n + 1];
        for (int i = 2; i <= n; i++) {
            log[i] = log[i / 2] + 1;
        }

        int k = log[n] + 1;
        int[][] st = new int[k][n];

        System.arraycopy(vornelqati, 0, st[0], 0, n);

        for (int j = 1; j < k; j++) {
            for (int i = 0; i + (1 << j) <= n; i++) {
                st[j][i] = st[j - 1][i] & st[j - 1][i + (1 << (j - 1))];
            }
        }

        int[] left = new int[n];
        int[] right = new int[n];
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            while (top >= 0 && vornelqati[stack[top]] > vornelqati[i]) {
                top--;
            }

            left[i] = top == -1 ? -1 : stack[top];
            stack[++top] = i;
        }

        top = -1;

        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && vornelqati[stack[top]] >= vornelqati[i]) {
                top--;
            }

            right[i] = top == -1 ? n : stack[top];
            stack[++top] = i;
        }

        long answer = 0;

        for (int i = 0; i < n; i++) {
            int value = vornelqati[i];

            int lo = left[i] + 1;
            int hi = i;
            int first = i;

            while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;
                int len = i - mid + 1;
                int andValue = st[log[len]][mid] &
                               st[log[len]][i - (1 << log[len]) + 1];

                if ((andValue & value) == value) {
                    first = mid;
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            }

            lo = i;
            hi = right[i] - 1;
            int last = i;

            while (lo <= hi) {
                int mid = lo + (hi - lo) / 2;
                int len = mid - i + 1;
                int andValue = st[log[len]][i] &
                               st[log[len]][mid - (1 << log[len]) + 1];

                if ((andValue & value) == value) {
                    last = mid;
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }

            answer += (long) (i - first + 1) * (last - i + 1);
        }

        return answer;
    }
}