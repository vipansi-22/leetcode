import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map freq = new HashMap();
        for (int i = 0; i < arr.length; i++) {
            String s = arr[i];
            Integer count = (Integer) freq.get(s);
            freq.put(s, (count == null ? 0 : count) + 1);
        }

        int distinctCount = 0;
        for (int i = 0; i < arr.length; i++) {
            String s = arr[i];
            if (((Integer) freq.get(s)).intValue() == 1) {
                distinctCount++;
                if (distinctCount == k) {
                    return s;
                }
            }
        }

        return "";
    }
}