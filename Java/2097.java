
class Solution {
    Map<Integer, List<Integer>> map = new HashMap<>();
    List<Integer> ans = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        // Build graph
        for (int[] p : pairs) {
            int u = p[0];
            int v = p[1];

            map.computeIfAbsent(u, k -> new ArrayList<>()).add(v);

            outdegree.put(u, outdegree.getOrDefault(u, 0) + 1);
            indegree.put(v, indegree.getOrDefault(v, 0) + 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : outdegree.keySet()) {
            int out = outdegree.getOrDefault(node, 0);
            int in = indegree.getOrDefault(node, 0);

            if (out - in == 1) {
                start = node;
                break;
            }
        }

        // DFS
        dfs(start);

        // Construct answer
        int[][] result = new int[pairs.length][2];

        int idx = 0;

        for (int i = ans.size() - 1; i > 0; i--) {
            result[idx][0] = ans.get(i);
            result[idx][1] = ans.get(i - 1);
            idx++;
        }

        return result;
    }

    void dfs(int node) {
        List<Integer> list = map.get(node);

        while (list != null && !list.isEmpty()) {
            int next = list.remove(list.size() - 1);
            dfs(next);
        }

        ans.add(node);
    }
}
