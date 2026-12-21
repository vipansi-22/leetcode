import java.util.*;

class Solution {
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        Boolean[][][] memo = new Boolean[n + 1][m + 1][OFFSET * 2 + 1];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        int idx = diff + OFFSET;
        if (idx < 0 || idx >= memo[0][0].length) {
            return false;
        }
        if (memo[i][j][idx] != null) {
            return memo[i][j][idx];
        }

        boolean ans = false;

        if (diff == 0) {
            if (i < n && Character.isDigit(s1.charAt(i))) {
                for (int[] opt : getLengths(s1, i)) {
                    if (dfs(s1, s2, opt[0], j, diff + opt[1], memo)) {
                        ans = true;
                        break;
                    }
                }
            } else if (j < m && Character.isDigit(s2.charAt(j))) {
                for (int[] opt : getLengths(s2, j)) {
                    if (dfs(s1, s2, i, opt[0], diff - opt[1], memo)) {
                        ans = true;
                        break;
                    }
                }
            } else if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        } else if (diff > 0) {
            if (j < m) {
                if (Character.isDigit(s2.charAt(j))) {
                    for (int[] opt : getLengths(s2, j)) {
                        if (dfs(s1, s2, i, opt[0], diff - opt[1], memo)) {
                            ans = true;
                            break;
                        }
                    }
                } else {
                    ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
                }
            }
        } else {
            if (i < n) {
                if (Character.isDigit(s1.charAt(i))) {
                    for (int[] opt : getLengths(s1, i)) {
                        if (dfs(s1, s2, opt[0], j, diff + opt[1], memo)) {
                            ans = true;
                            break;
                        }
                    }
                } else {
                    ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
                }
            }
        }

        memo[i][j][idx] = ans;
        return ans;
    }

    private List<int[]> getLengths(String s, int start) {
        int end = start;
        while (end < s.length() && Character.isDigit(s.charAt(end))) {
            end++;
        }

        Set<Integer> vals = partition(s, start, end, new HashMap<>());
        List<int[]> res = new ArrayList<>(vals.size());
        for (int v : vals) {
            res.add(new int[]{end, v});
        }
        return res;
    }

    private Set<Integer> partition(String s, int l, int r, Map<Long, Set<Integer>> cache) {
        long key = (((long) l) << 32) | (r & 0xffffffffL);
        if (cache.containsKey(key)) {
            return cache.get(key);
        }

        Set<Integer> res = new HashSet<>();
        res.add(Integer.parseInt(s.substring(l, r)));

        for (int mid = l + 1; mid < r; mid++) {
            Set<Integer> left = partition(s, l, mid, cache);
            Set<Integer> right = partition(s, mid, r, cache);
            for (int a : left) {
                for (int b : right) {
                    res.add(a + b);
                }
            }
        }

        cache.put(key, res);
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna