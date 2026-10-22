class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;

        int zero = 0;
        while (nums[zero] != 0) {
            zero++;
        }

        boolean ascending = true;
        boolean descending = true;

        for (int i = 0; i < n; i++) {
            if (nums[(zero + i) % n] != i) {
                ascending = false;
            }

            if (nums[(zero - i + n) % n] != i) {
                descending = false;
            }
        }

        int ans = Integer.MAX_VALUE;

        if (ascending) {
            ans = Math.min(zero, n - zero + 2);
        }

        if (descending) {
            ans = Math.min(ans, Math.min(n - zero, zero + 2));
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}