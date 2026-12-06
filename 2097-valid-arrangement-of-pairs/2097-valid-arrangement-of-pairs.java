import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map adj = new HashMap();
        Map inDegree = new HashMap();
        Map outDegree = new HashMap();

        for (int i = 0; i < pairs.length; i++) {
            int u = pairs[i][0];
            int v = pairs[i][1];

            if (!adj.containsKey(u)) {
                adj.put(u, new ArrayDeque());
            }
            ((Deque) adj.get(u)).addLast(v);

            Integer outU = (Integer) outDegree.get(u);
            outDegree.put(u, (outU == null ? 0 : outU) + 1);

            Integer inV = (Integer) inDegree.get(v);
            inDegree.put(v, (inV == null ? 0 : inV) + 1);
        }

        int startNode = pairs[0][0];
        for (Object key : outDegree.keySet()) {
            Integer node = (Integer) key;
            int outD = ((Integer) outDegree.get(node)).intValue();
            int inD = inDegree.containsKey(node) ? ((Integer) inDegree.get(node)).intValue() : 0;
            if (outD - inD == 1) {
                startNode = node.intValue();
                break;
            }
        }

        List path = new ArrayList();
        Deque stack = new ArrayDeque();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = ((Integer) stack.peek()).intValue();
            Deque neighbors = (Deque) adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pollFirst());
            } else {
                path.add(curr);
                stack.pop();
            }
        }

        int[][] result = new int[pairs.length][2];
        int idx = 0;
        for (int i = path.size() - 1; i > 0; i--) {
            result[idx][0] = ((Integer) path.get(i)).intValue();
            result[idx][1] = ((Integer) path.get(i - 1)).intValue();
            idx++;
        }

        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna