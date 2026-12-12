/**
Using Dijkstra
*/
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        int[] delayFromK = new int[n+1];
        Arrays.fill(delayFromK, Integer.MAX_VALUE);
        delayFromK[k] = 0;

        //build adj list
        List<List<int[]>> adjList = new ArrayList<>();
        for(int i = 0; i <= n; i++){
            adjList.add(new ArrayList<>());
        }

        for(int[] edge : times){
            int u = edge[0], v = edge[1], t = edge[2];
            adjList.get(u).add(new int[]{v, t});
        }

        //Dijkstra
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        minHeap.offer(new int[]{k, 0});

        while(!minHeap.isEmpty()){

            int[] curr = minHeap.poll();
            int u = curr[0], delay = curr[1];

            if(delay > delayFromK[u]){
                continue;
            }

            //relax nbrs
            for(int[] edge : adjList.get(u)){
                
                int v = edge[0], t = edge[1];
                int relaxedDelay = delay + t;

                if(relaxedDelay < delayFromK[v]){
                    delayFromK[v] = relaxedDelay;
                    minHeap.offer(new int[]{v, relaxedDelay});
                }

            }

        }

        int timeNeeded = -1;
        for (int i = 1; i <= n; i++){
            if(delayFromK[i] == Integer.MAX_VALUE){
                return -1;
            }

            timeNeeded = Math.max(timeNeeded, delayFromK[i]);
        }
        
        return timeNeeded;
    }
}
