class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n, i + lights[i] + 1);

                diff[left]++;
                diff[right]--;
            }
        }

        int ans = 0;
        int cover = 0;

        for (int i = 0; i < n; i++) {
            cover += diff[i];

            if (cover == 0) {
                ans++;
                cover++;
                diff[Math.min(n, i + 3)]--;
            }
        }

        return ans;
    }
}