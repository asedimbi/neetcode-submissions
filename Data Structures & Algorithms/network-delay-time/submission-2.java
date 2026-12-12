class Solution {

    public int networkDelayTime(int[][] times, int n, int k) {

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        // Weighted adjacency list
        List<List<int[]>> adjList = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int[] edge : times) {
            int u = edge[0], v = edge[1], weight = edge[2];
            adjList.get(u).add(new int[]{v, weight});
        }

        // Heap entries: {vertex, accumulated distance}
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );

        minHeap.offer(new int[]{k, 0});

        int nodesReached = 0;

        while (!minHeap.isEmpty()) {

            int[] entry = minHeap.poll();
            int u = entry[0], delay = entry[1];

            // Skip stale entries
            if (delay > dist[u]) {
                continue;
            }

            if (++nodesReached == n) {
                return delay;
            }

            for (int[] edge : adjList.get(u)) {

                int v = edge[0], weight = edge[1];
                int newDist = delay + weight;

                if (newDist < dist[v]) {
                    dist[v] = newDist;
                    minHeap.offer(new int[]{v, newDist});
                }
            }
        }

        return -1;
    }
}