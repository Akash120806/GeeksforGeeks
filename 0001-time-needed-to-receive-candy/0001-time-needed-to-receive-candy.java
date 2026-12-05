class Solution {
   static public int candyDistribution(int numAdults, int numChildren) {
        int time = 0;
        int pos = numChildren + 1;
        int candies = 12;

        if (pos <= 8)
            return 0;

        while (pos >= 1) {

            if (candies == 0) {
                time += 5;
                candies = 12;
            }

            int adults = Math.min(numAdults, 4);
            candies -= adults;
            numAdults -= adults;

            int children = Math.min(pos, 8);

            if (numAdults == 0 && pos < 8) {
                children = Math.min(pos, candies);
            } else {
                children = Math.min(pos, candies);
            }

            if (children == pos)
                return time;

            numChildren -= children;
            pos -= children;

            candies = 0;
        }

        return time;
    }
       
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna