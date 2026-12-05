
/**

1. root has no parents - And there is only one node without a parent.
2. Each node has only one parent - Tree has no cycle
3. all nodes are reachable from the root - there is only one connected component
4. 

It is an undirected graph. so its not easy to tell if u - v means that u is parent. v could also be parent
Interviewer to confirm this.

Correction after failed submission:
-----------------------------------

given an undirected graph, u-v can mean either way

1 - 2 - 3

can have root at 1, or 2, or 3 and still be valid trees in all 3 cases. so root need not be unique
only the below are needed

1. one connected component. one dfs should find all nodes
2. no cycles. which we are already checking
3. no cycles logic to be adjusted. Exculde immediate parent from checking in current dfs level

*/
class Solution {
    public boolean validTree(int n, int[][] edges) {

        int[] states = new int[n];
        List<List<Integer>> adjList = new ArrayList<>();

        for(int i = 0; i < n ; i++){
            adjList.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0], v = edge[1];

            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }

        //one component totally. (can verify cycle also from the same dfs)
        //if we start with root, every node should be reachable

        int components = 0;
        for(int i = 0; i < n; i++){

            if(states[i] == 0) {
                components++;

                if(dfsHasCycle(0, -1, adjList, states)){
                    System.out.println("Graph has a cycle");
                    return false;
                }
                
            } 
        }

        if(components != 1){
            System.out.println("Does not have unique components : " + components);
            return false;
        }
        
        for(int i = 0; i < n; i++){
            if(states[i] != 2){
                System.out.println("Node is not reachable from root : " + i);
                return false;
            }
        }

        return true;

    }


    private boolean dfsHasCycle(int i, int parent, List<List<Integer>> adjList, int[] states){

        if(states[i] == 1){
            return true;
        }

        if(states[i] == 2){
            return true; // we should not be able to visit a node twice with one single DFS starting point
        }

        states[i] = 1;
        
        for(int j : adjList.get(i)){
            if(j != parent && dfsHasCycle(j, i, adjList, states)){
                return true;
            }
        }

        states[i] = 2;
        return false;

    }
}
