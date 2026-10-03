class Solution {

    public long maxPairStrength(int[] nums) {

        long maxStrength = 0;

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                long gcdValue = findGCD(nums[i], nums[j]);

                long numerator = (long) nums[i] * (long) nums[j];

                long denominator = gcdValue * gcdValue;

                long strength = numerator / denominator;

                if (strength > maxStrength) {
                    maxStrength = strength;
                }
            }
        }

        return maxStrength;
    }

    public long findGCD(long a, long b) {

        while (b != 0) {

            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}