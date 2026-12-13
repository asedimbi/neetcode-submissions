class Solution {

    static class UnionFind {

        private final int[] parent;
        private final int[] size;

        public UnionFind(int n) {
            parent = IntStream.range(0, n).toArray();

            size = new int[n];
            Arrays.fill(size, 1);
        }

        private int find(int u) {
            if (parent[u] == u) {
                return u;
            }

            return parent[u] = find(parent[u]);
        }

        private boolean union(int u, int v) {

            int rootu = find(u), rootv = find(v);

            if (rootu == rootv) {
                return false;
            }

            if (size[rootu] >= size[rootv]) {
                parent[rootv] = rootu;
                size[rootu] += size[rootv];
            } else {
                parent[rootu] = rootv;
                size[rootv] += size[rootu];
            }

            return true;
        }
    }

    public int minCostConnectPoints(int[][] points) {

        int n = points.length;

        UnionFind uf = new UnionFind(n);

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[2], b[2])
        );

        // Generate unique undirected edges
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                int dist =
                    Math.abs(points[i][0] - points[j][0]) +
                    Math.abs(points[i][1] - points[j][1]);

                minHeap.offer(new int[]{i, j, dist});
            }
        }

        int components = n;
        int cost = 0;

        while (components > 1) {

            int[] edge = minHeap.poll();

            if (uf.union(edge[0], edge[1])) {
                components--;
                cost += edge[2];
            }
        }

        return cost;
    }
}