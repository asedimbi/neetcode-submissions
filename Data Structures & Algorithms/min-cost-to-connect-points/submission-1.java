/**
input is only points.

distances have to be computed.
each point can connect to every other point. there can be overlapping paths.

that means distances can be relaxed like we do in Dijkstra?
but what is source, and what is dest. its undirected too.

0,0 -> 2,2 4
00 -> 2,4 6
00 -> 33 6
00 -> 4,2 6


22 -> we already saw (00 - 22) should we resave?
22 -> 24 2
22 -> 22 2
22 -> 33 2
22 -> 42 2

24 -> (we already saw 00, 22)
24 -> 33 2
24 -> 42 6

33 -> 42

edges are unique actually.
should be able to start at any vertex and arrive at the same result

considering local adjascent minimal distance may not be right choise.
we need to traverse a path and then find the total cost. if that is the smallest we can send the path

if we do every possible dfs and find the least cost one.
we stop dfs when path length = n
we keep track of visited.
no this is not even a traversal

given image looks like a T
it does not mean we go from 00 to 22 to 33 and then once top to 24 and then bottom to 42

ohh.. this is a minimum spanning tree
spanning tree is a tree that contains all nodes in a graph.
the one that has min weight sum is the min spanning tree

how do we even find a spanning tree?
if we have all edges listed.

and we pick the smallest edge first,
then the smallest one next, then smallest one next. would that work?

think of a union find, where we get a cycle we can stop the unions and we have a spanning tree
if we take the min edge lengths at each step, may be we will get the min spanning tree?

wish there were more examples. we can make using the test cases. but i cannot see distances. make it simpler


yes min spanning tree is correct.
making union find min spanning tree is Kruskal's algorithm

we know how to make union find for simple integer vertices
0 to n-1

here we have points int[], how do we represent them?
may be point->index map
we also need edge lengths

ok. we can do one thing.
each point in the input array has an  index that itself will be considered vertex.
we measure all edge distances. and keep it in an array list of int[u,v, w]
oh no.. we need to offer them to priority queue compare w
minHeap.

cool

*/
class Solution {

    class UnionFind{

        int[] parent;
        int[] size;

        public UnionFind(int n){
            parent = new int[n];
            size = new int[n];

            //every element is its own parent
            for(int i=0; i<n; i++){
                parent[i] = i;
            }// there is an easier range init collections.range

            Arrays.fill(size, 1);
        }

        private int find(int u){
            if(parent[u] == u){
                return u;
            }

            return parent[u] = find(parent[u]); //find and compress path to root
        }

        private boolean union(int u, int v){
            int rootu = find(u);
            int rootv = find(v);

            if(rootu == rootv){
                return false; //already connected
            }

            if(size[rootu] >= size[rootv]){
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
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));

        //compute distances and put in a minHeap
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                int dist = Math.abs(points[i][0] - points[j][0]) + Math.abs(points[i][1] - points[j][1]);
                minHeap.offer(new int[]{i, j, dist});
            }
        }

        //min spanning tree - kruskal's
        int components = n;
        int cost = 0;
        while(components > 1){
            int[] edge = minHeap.poll();

            if(!uf.union(edge[0], edge[1])){
                continue;
            }else{
                components--;
                cost += edge[2];
            }
        }

        return cost;
    }
}
