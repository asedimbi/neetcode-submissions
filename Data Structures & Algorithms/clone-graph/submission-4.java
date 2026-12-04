/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        
        if(node == null){
            return null;
        }

        Map<Integer, Node> cloneMap = new HashMap<>();
        Queue<Node> queue = new ArrayDeque<>();

        cloneMap.put(node.val, new Node(node.val));
        queue.offer(node);

        while(!queue.isEmpty()){

            Node curr = queue.poll();
            Node currClone = cloneMap.get(curr.val);

            for(Node nbr : curr.neighbors){

                if(!cloneMap.containsKey(nbr.val)){ //we have not visited this node yet
                
                    cloneMap.put(nbr.val, new Node(nbr.val));
                    queue.offer(nbr); //so that we can process its neigbors in the next level
                }

                //add each neighbor to cloned node neighbors list
                currClone.neighbors.add(
                    cloneMap.get(nbr.val)
                );

            }

        }

        return cloneMap.get(node.val);
    }
}