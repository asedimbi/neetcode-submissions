/**

Using union find representation of the graph
if we keep adding edges uf.union(u, v)
the edge where we get the union value as false is the one that introduces cycle.

can be returned easily

*/
class Solution {

    class UnionFind{

        int[] parent;
        int[] sizes;

        public UnionFind(int n){
            this.parent = IntStream.range(0, n).toArray();
            this.sizes = new int[n];
            Arrays.fill(sizes, 1);
        }

        public int find(int node){
            if(node == parent[node]){
                return node;
            }

            return parent[node] = find(parent[node]);
        }

        public boolean union(int u, int v){

            int rootu = find(u), rootv = find(v);

            if(rootu == rootv){
                return false;
            }

            if(sizes[rootu] >= sizes[rootv]){
                parent[rootv] = parent[rootu];
                sizes[rootu] += sizes[rootv];
            } else {
                parent[rootu] = parent[rootv];
                sizes[rootv] += sizes[rootu];
            }

            return true;

        }

    }



    public int[] findRedundantConnection(int[][] edges) {

        UnionFind uf = new UnionFind(edges.length + 1);
        

        for(int[] edge : edges){

            if(!uf.union(edge[0], edge[1])){
                return edge;
            }

        }

        return new int[]{};
    }
}
