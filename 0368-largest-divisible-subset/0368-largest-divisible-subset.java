class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
 ArrayList<Integer> l = new ArrayList<>();

        Arrays.sort(nums);

        int n = nums.length;
        int[] dp = new int[n];
        int[] hash = new int[n];

        Arrays.fill(dp, 1);

        for (int i = 0; i < n; i++) {
            hash[i] = i;
        }

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] % nums[j] == 0) {
                    if (dp[j] + 1 > dp[i]) {
                        dp[i] = dp[j] + 1;
                        hash[i] = j;
                    }
                }
            }
        }

        int mx = 1;
        int mx_ind = 0;

        for (int i = 0; i < n; i++) {
            if (dp[i] > mx) {
                mx = dp[i];
                mx_ind = i;
            }
        }

        l.add(nums[mx_ind]);

        while (mx_ind != hash[mx_ind]) {
            mx_ind = hash[mx_ind];
            l.add(nums[mx_ind]);
        }

        Collections.reverse(l);

        return l;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna