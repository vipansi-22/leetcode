class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        
        if (m == 0) {
            return true;
        }
        if (m > n) {
            return false;
        }

        int[] prefix = new int[m + 1];
        prefix[0] = 0;
        int j = 0;
        for (int i = 0; i < m; i++) {
            while (j < n && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < n) {
                prefix[i + 1] = j + 1;
                j++;
            } else {
                prefix[i + 1] = n + 1;
            }
        }

        int[] suffix = new int[m + 1];
        suffix[m] = n;
        j = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suffix[i] = j;
                j--;
            } else {
                suffix[i] = -1;
            }
        }

        for (int i = 0; i < m; i++) {
            if (prefix[i] < suffix[i + 1]) {
                return true;
            }
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna