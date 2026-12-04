class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        int[] states = new int[numCourses];
        List<List<Integer>> adjList = new ArrayList<>();
        Set<Integer> hasPre = new HashSet<>();

        for(int i = 0; i < numCourses; i++){
            adjList.add(new ArrayList<>());
        }

        for(int[] pre : prerequisites){
            int u = pre[0], v = pre[1];

            adjList.get(v).add(u);
        }

        List<Integer> result = new ArrayList<>();

        // System.out.println(adjList);

        for(int i = 0; i < numCourses; i++){
            if(states[i] == 0){
            
                if(dfsHasCycle(i, adjList, states, result)){
                    return new int[]{};
                }

            }
        }

        // System.out.println(result);

        Collections.reverse(result);
        int[] schedule = result.stream()
                       .mapToInt(Integer::intValue)
                       .toArray();

        return schedule;
    }

    private boolean dfsHasCycle(int v, List<List<Integer>> adjList, int[] states, List<Integer> result){

        if(states[v] == 1){
            return true;
        }

        if(states[v] == 2){
            return false;
        }

        states[v] = 1;

        for(int nextV : adjList.get(v)){
            if(dfsHasCycle(nextV, adjList, states, result)){
                return true;
            }
        }

        states[v] = 2;
        result.add(v);
        return false;
    }
}
