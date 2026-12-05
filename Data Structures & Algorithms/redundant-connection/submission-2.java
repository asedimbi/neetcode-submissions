class Solution {

    public int[] findRedundantConnection(int[][] edges) {

        int n = edges.length;

        int[] states = new int[n + 1];

        List<List<Integer>> adjList = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int[] edge : edges) {

            int u = edge[0], v = edge[1];

            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }

        List<Integer> path = new ArrayList<>();
        Set<Integer> cycleNodes = new HashSet<>();

        dfs(1, -1, adjList, states, path, cycleNodes);

        // Find the last edge belonging to the cycle
        for (int i = edges.length - 1; i >= 0; i--) {

            int u = edges[i][0];
            int v = edges[i][1];

            if (cycleNodes.contains(u) &&
                cycleNodes.contains(v)) {

                return edges[i];
            }
        }

        return new int[]{};
    }

    private boolean dfs(
            int curr,
            int parent,
            List<List<Integer>> adjList,
            int[] states,
            List<Integer> path,
            Set<Integer> cycleNodes) {

        if (states[curr] == 1) {

            // Extract only the cycle portion of the path
            for (int i = path.size() - 1; i >= 0; i--) {

                int node = path.get(i);
                cycleNodes.add(node);

                if (node == curr) {
                    break;
                }
            }

            return true;
        }

        if (states[curr] == 2) {
            return false;
        }

        states[curr] = 1;
        path.add(curr);

        for (int nbr : adjList.get(curr)) {

            if (nbr != parent &&
                dfs(nbr, curr, adjList, states, path, cycleNodes)) {

                return true;
            }
        }

        states[curr] = 2;
        path.remove(path.size() - 1);

        return false;
    }
}