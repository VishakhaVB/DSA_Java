class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int ans = 0;

        for (int k = 1; k <= n; k++) {
            if (n % k != 0) continue;

            boolean valid = true;
            int prev = Integer.MIN_VALUE;

            for (int start = 0; start < n; start += k) {
                int drops = 0;
                int dropIndex = -1;

                for (int j = start; j < start + k - 1; j++) {
                    if (nums[j] > nums[j + 1]) {
                        drops++;
                        dropIndex = j;
                    }
                }

                if (drops > 1 ||
                    (drops == 1 && nums[start + k - 1] > nums[start])) {
                    valid = false;
                    break;
                }

                int min = nums[start];
                int max = nums[start];

                for (int j = start + 1; j < start + k; j++) {
                    min = Math.min(min, nums[j]);
                    max = Math.max(max, nums[j]);
                }

                if (min < prev) {
                    valid = false;
                    break;
                }

                prev = max;
            }

            if (valid) ans += k;
        }

        return ans;
    }
}