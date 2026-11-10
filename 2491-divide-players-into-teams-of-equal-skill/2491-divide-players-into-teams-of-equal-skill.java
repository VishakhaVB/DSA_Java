class Solution {
    public long dividePlayers(int[] skill) {
        Arrays.sort(skill);

        int n = skill.length;
        int target = skill[0] + skill[n - 1];
        long ans = 0;

        for (int i = 0; i < n / 2; i++) {
            int sum = skill[i] + skill[n - 1 - i];

            if (sum != target) {
                return -1;
            }

            ans += (long) skill[i] * skill[n - 1 - i];
        }

        return ans;
    }
}