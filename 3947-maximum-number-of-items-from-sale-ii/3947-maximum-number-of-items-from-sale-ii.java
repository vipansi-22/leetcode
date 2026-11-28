import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        long minPrice = Long.MAX_VALUE;
        int maxFactor = 0;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        Map<Integer, Long> freeMemo = new HashMap<>();
        long[][] bundles = new long[n][2];

        for (int i = 0; i < n; i++) {
            int f = items[i][0];
            Long count = freeMemo.get(f);
            if (count == null) {
                long total = 0;
                for (int mult = f; mult <= maxFactor; mult += f) {
                    total += freq[mult];
                }
                count = total - 1;
                freeMemo.put(f, count);
            }
            bundles[i][0] = items[i][1];
            bundles[i][1] = count;
        }

        Arrays.sort(bundles, (a, b) -> Long.compare(a[0], b[0]));

        long rem = budget;
        long ans = 0;

        for (int i = 0; i < n; i++) {
            long price = bundles[i][0];
            long count = bundles[i][1];
            if (price >= 2 * minPrice) {
                break;
            }
            long canBuy = Math.min(count, rem / price);
            ans += canBuy * 2;
            rem -= canBuy * price;
        }

        ans += rem / minPrice;
        return (int) ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna