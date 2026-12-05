class Solution {
    public int countComponents(int n, int[][] edges) {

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


        int components = 0;
        for(int i = 0; i < n; i++){

            if(!visited[i]) {
                components++;
                dfs(i, -1, adjList, visited);
            } 
        }

        return components;

    }

    private void dfs(
            int curr,
            int parent,
            List<List<Integer>> adjList,
            boolean[] visited) {

        if (visited[curr]) {
            return;
        }

        visited[curr] = true;

        for (int nbr : adjList.get(curr)) {

            if (nbr != parent)
                dfs(nbr, curr, adjList, visited);
        }
    }
}
