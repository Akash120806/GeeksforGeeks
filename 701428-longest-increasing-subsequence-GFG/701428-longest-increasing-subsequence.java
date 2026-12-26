class Solution {
    public int lis(int arr[]) {
        // code here
        int[] nums=arr.clone();
        int n = nums.length;
                if (n == 0) {
                    return 0;
                }

                int[] dp = new int[n];
                int answer = 1;

                for (int i = 0; i < n; i++) {
                    dp[i] = 1;

                    for (int j = 0; j < i; j++) {
                        if (nums[j] < nums[i]) {
                            dp[i] = Math.max(dp[i], dp[j] + 1);
                        }
                    }

                    answer = Math.max(answer, dp[i]);
                }

                return answer;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna