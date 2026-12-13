/**

since it is a 2x2 grid there can be multiple ways to reach the bottom right from top left.
we need not wait until the max column height is reached by the water level.

if we can detect that the cells are connect top left and botto right i mean.
if they belong to one component, we can say someone can swim.

with each increasing t, which ever cells are less than t will become swimmable.
the directions swimmable are immediate top, left, right bottom. +1 cell
but we can think of them as edges 4 new possible edges are formed.

if we keep adding to a union find and we have areConnected(topLeft, bottomRight) == true, then we can return t

each cell in the grid can be represented as 0 to (n-1)*(n-1) array of indexes
we can note down self as parent and size of course.

recommended time is n2Logn
if we sort the array totally, we will make it n2longn time

smallest heights should connect first.
we iterate on time t>0 and decrement it
waterLevel ++

any cell less that waterLevel will be sent to the union, but only its adjacent ones that are already underwater should be considered for union.

we can maintain another 2d array of what cells are submersed (like visited)
we can check the adjacent 4, if cellAdj is already submersed, we can send uf.union(cellAdj, cell);
any one of the 4 corners is ok. we should check bounds and know what is the index value of the cellAdj, and cell in the UnionFind.

i can have a class cell{
    int[]{i,j},
    int ht;
    int ufCellIndex;
}

sort based on heights and keep in an array? seems overkill. 


note: we could have local dips surrounded by heights. they will remain unconnected.
so we should try to connect all unconnected cells in each run. no just check 4 adjacent for each cell that is getting processed.

that way if we connect with one side, the remaining 3 will be checked and any unconnected component will get connected

we are checking if final answer is connected at every union. that should be ok. not repetitive.

*/
class Solution {

    class UnionFind{

        int[] parent;
        int[] size;

        public UnionFind(int n){
            parent = IntStream.range(0, n).toArray();
            size = new int[n];
            Arrays.fill(size, 1);
        }

        private int find(int u){
            if(parent[u] == u)
                return u;

            return parent[u] = find(parent[u]);
        }

        private boolean union(int u, int v){

            int rootu = find(u);
            int rootv = find(v);

            if(rootu == rootv){
                return false;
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

        private boolean areConnected(int u, int v){
            return find(u) == find(v);
        }

    }

    public int swimInWater(int[][] grid) {
        
        int n = grid.length;
        UnionFind uf = new UnionFind(n*n);

        int src = 0, dest = n*n - 1;

        List<int[]> heights = new ArrayList<>();
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n ; j++){
                heights.add(new int[]{i, j, grid[i][j]});
            }
        }

        heights.sort((a,b) -> Integer.compare(a[2], b[2]));

        int waterLevel = 0;

        for(int[] cell : heights){
            int row = cell[0];
            int col = cell[1];
            waterLevel = cell[2];

            //add to union find
            addToUnionFind(row, col, grid, waterLevel, uf);
            // System.out.println(
            //     "Water: " + waterLevel +
            //     " | Src root: " + uf.find(src) +
            //     " | Dest root: " + uf.find(dest)
            // );


            if(uf.areConnected(src, dest)){
                return waterLevel;
            }
        }

        return -1;

    }
    
    private void addToUnionFind(int row, int col, int[][] grid, int waterLevel, UnionFind uf){

        int[][] directions = new int[][]{{1,0}, {-1,0}, {0,1}, {0,-1}};
        int n = grid.length;

        for(int[] dir : directions){
            int r = row + dir[0];
            int c = col + dir[1];

            if( r >= 0 && r < n && c >= 0 && c < n){
                if(grid[r][c] <= waterLevel){

                    
                    
                    int uIndex = row * n + col;
                    int vIndex = r * n + c;

                    // System.out.println("Union: " + uIndex + ", " + vIndex);

                    uf.union(uIndex, vIndex);
                }
            }

        }
    }
}
