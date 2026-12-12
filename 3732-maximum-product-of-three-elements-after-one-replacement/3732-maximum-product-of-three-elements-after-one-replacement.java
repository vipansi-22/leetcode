import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long LIMIT = 100_000L;

        long cand1 = LIMIT * nums[n - 1] * nums[n - 2];
        long cand2 = LIMIT * nums[0] * nums[1];
        long cand3 = -LIMIT * nums[0] * nums[n - 1];

        long ans = Math.max(cand1, Math.max(cand2, cand3));

        if (n >= 4) {
            long orig1 = (long) nums[n - 1] * nums[n - 2] * nums[n - 3];
            long orig2 = (long) nums[0] * nums[1] * nums[n - 1];
            ans = Math.max(ans, Math.max(orig1, orig2));
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna