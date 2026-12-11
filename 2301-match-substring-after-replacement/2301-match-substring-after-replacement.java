class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        
        if (m > n) {
            return false;
        }

        boolean[][] canReplace = new boolean[128][128];
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {
            boolean possible = true;
            for (int j = 0; j < m; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                
                if (sChar != subChar && !canReplace[subChar][sChar]) {
                    possible = false;
                    break;
                }
            }
            if (possible) {
                return true;
            }
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna