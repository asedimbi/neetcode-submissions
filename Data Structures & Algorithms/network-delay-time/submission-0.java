/** weighted graph -weights are time delays
graph is directed
starting vertex number is 1, ending is n (careful)
delay time is >=0 non negative

int k is the starting node sending signal.
min time it takes for all nodes to receive the signal from source k. 

if we cannot reach all nodes, then return -1 


standard edge relaxation
if any vertex's distance to source remains INF, then we have a unreachable component. return -1
or retrun the relaxed distances.

We will need a init distance array INFs
we will need a adjList rep of edges.

we need a BFS

*/
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        
        int[] delayFromK = new int[n+1]; // 1 to n vertices. do not use 0
        Arrays.fill(delayFromK, Integer.MAX_VALUE);
        delayFromK[k] = 0;
        delayFromK[0] = 0;

        //prepare adjList and iterate over that in BFS
        List<List<int[]>> adjList = new ArrayList<>();
        for(int i = 0; i <= n; i++){
            adjList.add(new ArrayList<>());
        }

        for(int[] edge: times){
            int u = edge[0], v = edge[1], t = edge[2];
            adjList.get(u).add(new int[]{v, t}); //directed, one side is enough. will never get 0 vertex
        }

        
        // for(int i = 1; i<adjList.size(); i++){
        //     List<int[]> edges = adjList.get(i);
        //     for(int[] edge: edges){
        //         int v = edge[0], t = edge[1]; 
        //         System.out.println(i + " : [ " + v +", " + t + " ]");
        //     }  
        // }
        
        

        //BFS
        Queue<Integer> delayQueue = new ArrayDeque<>();
        delayQueue.offer(k);

        while(!delayQueue.isEmpty()){

            int curr = delayQueue.poll();
            // System.out.println("Curr : " + curr);

            for(int[] nbr: adjList.get(curr)){
                // System.out.println("Curr : " + curr + " nbr : " + nbr[0]);
                int next = nbr[0], delay = nbr[1];
                int newDelay = delayFromK[curr] + delay;
                if(newDelay < delayFromK[next]){
                    delayFromK[next] = newDelay;
                    delayQueue.offer(next);
                    // System.out.println(Arrays.toString(delayFromK));
                }

            }

        }
        
        int timeNeeded = -1;
        for(int i = 1; i <= n; i++){
            if(delayFromK[i] == Integer.MAX_VALUE){
                return -1;
            }

            timeNeeded = Math.max(timeNeeded, delayFromK[i]);
        }

        return timeNeeded;

    }
}
