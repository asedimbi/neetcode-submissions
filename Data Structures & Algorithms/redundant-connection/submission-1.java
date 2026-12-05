/**
As usual try to build the adjList
then we already know it is one connected component

so start dfs at 0 and it will have a cycle.

when we get a cycle. we need to save the edge
edge can be u-v or v-u so lets save both.

0
|
1 - 2 - 3 - 10 - 11
|       |        |
4 - 5 - 6 - 9    12 -13 
    |\   
    7 8

say (3-6) is the culprit. we will detect the cycle at edge (4-1)
from 1 to 4 if we traverse and remember nodes, then we can tell the cycle

1 -> 2 -> 3 -> 6 -> 5 -> 4 -> 1

this can be done simply by remembering the path from the dfs start.

0 -> 1 -> ....
say we go to 10 at node 3 adjList(10, 6). at 10 we did not detect cycle and 10 goes to state 2, we can remove 10 from the path 3 (state 1) -> 10 (state 1) -> 11 (st 1) -> 12 (st 1) -> 13 (st 2)
remove from path
13, 12, 11, 10
continue 
3 -> 6 (st1) -> 5(st1) - 4(st 1) -> 1(st 1)


how can one edge give multipe cycles? un less there is already a cycle and adding new edge incread the count of cycles.

oh.. ok, in the cycle there can be multiple edges forming the cycle.
out of them we should return the edge that is last in input edges.

we have to form a path that makes the cycle.

so when we detect cycle - 

*/
class Solution {
    public int[] findRedundantConnection(int[][] edges) {

        //given n == edges.length
        int n = edges.length;
        Map<Integer, Integer> states = new HashMap<>();
        Map<Integer, List<Integer>> adjMap = new HashMap<>();
        List<List<Integer>> cyclePath = new ArrayList<>(); 
        Map<List<Integer>, Integer> edgeIndex = new HashMap<>();

        for(int i = 0; i < edges.length; i++){
            int u = edges[i][0], v = edges[i][1];

            adjMap.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            adjMap.computeIfAbsent(v, k -> new ArrayList<>()).add(u);

            edgeIndex.put(List.of(u,v), i);
            edgeIndex.put(List.of(v,u), i);
        }

        for(int i = 1; i < n+1 ; i++){
            states.put(i, 0);
        }

        for(Map.Entry<Integer, List<Integer>> entry : adjMap.entrySet()){
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        //Connected component. so start at 0 DFS

        int v = dfsHasCycleAt(1, -1, adjMap, states, cyclePath);

        System.out.println("Cycle Detected At : " + v);

        for(List<Integer> edge : cyclePath){
            System.out.print(edge+ " -> ");
        }

        System.out.println();


        //cyclePath is filled.
        int maxIndex = -1;
        int[] result = new int[2];

        // for(Map.Entry<int[], Integer> entry : edgeIndex.entrySet()){
        //     System.out.println(entry.getKey() + " -> " + entry.getValue());
        // }


        for(List<Integer> edge : cyclePath){
            // System.out.println(Arrays.toString(edge));

            if(edgeIndex.containsKey(edge) && maxIndex < edgeIndex.get(edge)){
                maxIndex = edgeIndex.get(edge);
                System.out.println(edge + " " + maxIndex);
                result = new int[]{edge.get(0), edge.get(1)};
            }
        }
        
        return edges[maxIndex];
        
    }

    private int dfsHasCycleAt(int curr, int parent, Map<Integer, List<Integer>> adjMap, 
        Map<Integer, Integer> states, List<List<Integer>> cyclePath){

            if(states.get(curr) == 1){
                //Add the node to cycle
                cyclePath.add(List.of(curr, parent)); //(4,1)
                return curr;
            }

            if(states.get(curr) == 2){
                return -1; // this is a safe node. not part of cycle
            }

            states.put(curr, 1);
            int v = -1;

            for(int nbr : adjMap.get(curr)){
                if(nbr != parent){

                    v = dfsHasCycleAt(nbr, curr, adjMap, states, cyclePath);

                    if(v == -1)
                    {
                        continue; // no cycle deteted yet
                    } else if ( v == -2 )
                    {
                        states.put(curr, 2); // cycle was completed. no need to include this level in cycle
                        return v;

                    } else{

                        if(v != curr){
                            cyclePath.add(List.of(curr, parent)); // (4,5), (5,6), (6,3), (3,2), (2,1), not (1,0)
                            states.put(curr, 2);
                            return v;
                        }

                        states.put(curr, 2);
                        return -2;
                    }
                }
            }


            states.put(curr, 2);
            return v;

        }
}
