class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        boolean[] hasBucket = new boolean[n];
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                if (i > 0 && hasBucket[i - 1]) {
                    continue;
                }
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    hasBucket[i + 1] = true;
                    buckets++;
                } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    hasBucket[i - 1] = true;
                    buckets++;
                } else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna