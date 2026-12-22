import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        if (k <= 0) {
            return s.length();
        }

        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(freq);
        int deletions = 0;
        int toDelete = distinct - k;
        for (int i = 0; i < 26 && toDelete > 0; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                toDelete--;
            }
        }

        return deletions;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna