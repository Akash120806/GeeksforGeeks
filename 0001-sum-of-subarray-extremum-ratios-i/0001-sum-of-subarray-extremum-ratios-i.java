class Solution {
    public double extremumRatioSum(int[] nums) {
        double sum = 0;
        double ratio = 0;
         int k = 0;
        for (int i = 0; i < nums.length ; i++) {
            double mx = Integer.MIN_VALUE;
            double mn = Integer.MAX_VALUE;
           
            for (int j = k; j < nums.length; j++) {
                mx = Math.max(mx, nums[j]);
                mn = Math.min(mn, nums[j]);
                ratio = mx / mn;
                sum += ratio;
            }
            k++;
        }
        return sum;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna