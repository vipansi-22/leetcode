import java.util.ArrayList;
import java.util.List;

class Solution {
    public String resultingString(String s) {
        List stack = new ArrayList();
        int n = s.length();

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (!stack.isEmpty()) {
                char top = ((Character) stack.get(stack.size() - 1)).charValue();
                if (areConsecutive(top, c)) {
                    stack.remove(stack.size() - 1);
                    continue;
                }
            }
            stack.add(Character.valueOf(c));
        }

        StringBuilder sb = new StringBuilder(stack.size());
        for (int i = 0; i < stack.size(); i++) {
            sb.append(((Character) stack.get(i)).charValue());
        }
        return sb.toString();
    }

    private boolean areConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna