class Solution {

    static class Fenwick {
        int n;
        long[] bit;

        Fenwick(int n) {
            this.n = n;
            bit = new long[n + 2];
        }

        void add(int idx, int val) {
            while (idx <= n) {
                bit[idx] += val;
                idx += idx & -idx;
            }
        }

        long sum(int idx) {
            long res = 0;
            while (idx > 0) {
                res += bit[idx];
                idx -= idx & -idx;
            }
            return res;
        }
    }

    public long countRatioSubarrays(int[] nums, int a, int b) {

        int n = nums.length;

        long[] pref = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            if ((nums[i - 1] & 1) == 0)
                pref[i] = pref[i - 1] + b;
            else
                pref[i] = pref[i - 1] - a;
        }

        long[] vals = pref.clone();
        Arrays.sort(vals);

        HashMap<Long, Integer> rank = new HashMap<>();
        int id = 1;
        for (long v : vals) {
            if (!rank.containsKey(v)) {
                rank.put(v, id++);
            }
        }

        Fenwick bit = new Fenwick(id + 2);

        long ans = 0;
        long inserted = 0;

        for (long x : pref) {
            int r = rank.get(x);

            long less = bit.sum(r - 1);
            ans += inserted - less;

            bit.add(r, 1);
            inserted++;
        }

        return ans;
    }
}