class Solution {

    public boolean validTree(int n, int[][] edges) {

        boolean[] visited = new boolean[n];
        List<List<Integer>> adjList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int[] edge : edges) {

            int u = edge[0], v = edge[1];

            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }

        // Check for cycles
        if (dfsHasCycle(0, -1, adjList, visited)) {
            return false;
        }

        // Check connectivity
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                return false;
            }
        }

        return true;
    }

    private boolean dfsHasCycle(
            int curr,
            int parent,
            List<List<Integer>> adjList,
            boolean[] visited) {

        if (visited[curr]) {
            return true;
        }

        visited[curr] = true;

        for (int nbr : adjList.get(curr)) {

            if (nbr != parent &&
                dfsHasCycle(nbr, curr, adjList, visited)) {

                return true;
            }
        }

        return false;
    }
}