/**
prereq is an array of edges.
dependency u - v means directed edges. u depends on v, v -> u is a good path.

atleast one of the vertices should not have any prereqs.

if we make an adj list, and traverse with vertices that have 0 indegree
we can compute longest no of courses path?

if any one of these reaches numCourse required, then we return true?

why should we start with vertex of indegree 0?

circular dependency caution
there can be multiple starting vertices. one of them could have a path that contains a circular dep.
others may not have circular dep.

so, even if there is a circle, sometimes, we could have a solution possible for this problem.

Correction:
- All courses have to be completed.
- the problem only needs to detect if there is a circular dependency which prevents all courses being completed
- when there is a cycle propagate that along dfs calls
- start dfs at all graph nodes and not only the zero-indegree ones
- global states will prevent re checking completed states, but will help if any node has cycle associated in its dfs


*/
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {


        int[] states = new int[numCourses];
        Map<Integer, List<Integer>> adjList = new HashMap<>();

        for(int i = 0; i < numCourses; i++){
            adjList.put(i, new ArrayList<>());
        }

        for (int[] pre : prerequisites) {
            int u = pre[0], v = pre[1];

            adjList.get(v).add(u);
        }

        for(int i = 0; i < numCourses; i++){
            if (states[i] == 0 && dfsHasCycle(i, adjList, states)) {
                return false;
            }
        }

        return true;
    }

    private boolean dfsHasCycle(int v, Map<Integer, List<Integer>> adjList, int[] states){

        if(states[v] == 1){
            System.out.println("Circular Dependency at : " + v);
            return true;
        }

        if(states[v] == 2){
            return false;
        }

        states[v] = 1;

        for(int nextV : adjList.get(v)){

            if(dfsHasCycle(nextV, adjList, states)){
                return true;
            }

        }

        states[v] = 2;
        return false;
    }
}
