import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }

        List[] groupGraph = new List[nextGroupId];
        int[] groupIndegree = new int[nextGroupId];
        for (int g = 0; g < nextGroupId; g++) {
            groupGraph[g] = new ArrayList();
        }

        List[] itemGraph = new List[n];
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList();
        }

        for (int i = 0; i < n; i++) {
            int toGroup = group[i];
            List deps = beforeItems.get(i);
            for (int k = 0; k < deps.size(); k++) {
                int prev = (Integer) deps.get(k);
                itemGraph[prev].add(i);
                itemIndegree[i]++;

                int fromGroup = group[prev];
                if (fromGroup != toGroup) {
                    groupGraph[fromGroup].add(toGroup);
                    groupIndegree[toGroup]++;
                }
            }
        }

        List groupOrder = topoSort(groupGraph, groupIndegree, nextGroupId);
        if (groupOrder.size() != nextGroupId) {
            return new int[0];
        }

        List itemOrder = topoSort(itemGraph, itemIndegree, n);
        if (itemOrder.size() != n) {
            return new int[0];
        }

        Map groupToItems = new HashMap();
        for (int g = 0; g < nextGroupId; g++) {
            groupToItems.put(g, new ArrayList());
        }

        for (int k = 0; k < itemOrder.size(); k++) {
            int item = (Integer) itemOrder.get(k);
            ((List) groupToItems.get(group[item])).add(item);
        }

        int[] ans = new int[n];
        int idx = 0;
        for (int k = 0; k < groupOrder.size(); k++) {
            int g = (Integer) groupOrder.get(k);
            List itemsInGroup = (List) groupToItems.get(g);
            for (int j = 0; j < itemsInGroup.size(); j++) {
                ans[idx++] = (Integer) itemsInGroup.get(j);
            }
        }

        return ans;
    }

    private List topoSort(List[] graph, int[] indegree, int count) {
        Queue queue = new LinkedList();
        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List order = new ArrayList();
        while (!queue.isEmpty()) {
            int curr = (Integer) queue.poll();
            order.add(curr);
            List neighbors = graph[curr];
            for (int i = 0; i < neighbors.size(); i++) {
                int next = (Integer) neighbors.get(i);
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna