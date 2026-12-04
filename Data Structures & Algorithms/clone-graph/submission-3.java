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

/*
I see a constructor that can create node with neighbors list. lets see if that is useful.
may be not.

if node not null, we can start with given node.
use cons with int value and make a clone node. we call it the head (though graph doesnot have a head)

we iterate on the  orignal node neighbors.
create a new node corresponding to each node.

Think its meaningful to process one level at a time. since that seems natural order here.
BFS.

what about visited? yes, we should not recreate visted nodes.

undirected graph --> u-v and v-u 
u should have v in neighbors
and v should have u in neighbors.

if we mark u as visited already, when processing v's neighbors, may be we will miss adding u
this is ok.

when we are cloning, we need the addresses of new nodes being created.
so it is better to track them in a map 1-> Node1
if we were to get something back.



can we resue that for visited tracking?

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

            Node curr = queue.poll(); //B
            Node cloneCurr = cloneMap.get(curr.val); //BB

            for(Node neighbor : curr.neighbors){ //B -> [E, F]

                if(!cloneMap.containsKey(neighbor.val)){

                    cloneMap.put(neighbor.val, new Node(neighbor.val));
                    queue.offer(neighbor);
                }

                cloneCurr.neighbors.add(
                    cloneMap.get(neighbor.val)
                );

            }
        }

        return cloneMap.get(node.val);
    }
}