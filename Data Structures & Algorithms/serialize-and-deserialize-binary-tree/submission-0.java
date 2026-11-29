/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */


/**
    Trees are in general written as inorder, preoder, postorder
    we already know how to reconstruct a binary tree
    from preorder + inorder arrays
    preorder = root, left, right
    inorder = left, root, right

    to have these, we need the arrays to be sent as strings
    "p[1,2,3,4,5]i[2,1,4,3,5]"
    further we can do:
    "p1,2,3,4,5i2,1,4,3,5"
    preorder = arrayfrom 'p'+1 to i
    inorder = arrayfrom 'i'+1 to string.length()


    or

    looking at NeetCode representation [1,2,3,null,null,4,5]
    we could send level order and deconstruct from level order? (include nulls)
                 1
               2      3
            N, N    4,          5
                   6, N     7,       8
                          N, 9    10, N

    seems feasible.

    1,2,3,N,N,4,5,N,N,N,N

    root = 1 (level size = 1)

    (level size must be 2)
    node = 2, node = 3

    could become difficult to keep track of parent nodes for each node
    as the levels become wider.


    Serialize using Level Order:

    1) Empty tree:

    T:; or R:;
    
    2) Only one node
    R:1,N,N;

    3) one side
    R:1,2,N,N,N;
    R:1,N,3,N,N;

    3) two sides
    R:1,2,3,N,N,N,N

    can there be more eaiser way?

    T:1,1L2,1R3,2L4

    we will run into probs if there are same values.

 */

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {

        StringBuilder sb = new StringBuilder("T");

        //Lets try level order iterate and append nodes. delimiter would be "," End would be ";"
        sb.append(levelOrder(root));
        
        System.out.println(sb.toString());

        return sb.toString();
   
    }

    private String levelOrder(TreeNode root){

        StringBuilder sb = new StringBuilder();

        Deque<TreeNode> levels = new LinkedList<>();
        levels.add(root);

        while(!levels.isEmpty()){
            
            TreeNode node = levels.poll();

            if(node != null){
                sb.append(node.val).append(",");
                levels.offer(node.left);
                levels.offer(node.right);
            }else{
                sb.append("N,");
            }
        // System.out.println(sb.toString());
        }

        sb.deleteCharAt(sb.length() - 1);
        sb.append(";"); //which represents end of the tree
        return sb.toString();
        
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if (data == null || data.length() == 0){
            return null;
        }

        String[] tokens = data.substring(1, data.length()-1).split(","); //remove T and ;
        //"T1000,N,1001,N,N,";  
        //["1000", "N", "1001", "N", "N"];

        

        if(tokens.length == 0 || tokens[0].equals("N")){
            return null;
        }
        Deque<TreeNode> levels = new LinkedList<>();
        TreeNode root = makeNode(tokens[0]);
        levels.offer(root);
        int t = 1;

        while(!levels.isEmpty()){
            TreeNode curr = levels.poll();

            if(curr != null){
                TreeNode l = makeNode(tokens[t++]);
                TreeNode r = makeNode(tokens[t++]);
                curr.left = l;
                curr.right = r;
                levels.offer(l);
                levels.offer(r);
            }else{

            }
        }
        

        return root;   
    }

    private TreeNode makeNode(String token){
        if(token.equals("N")){
            return null;
        }else{
            return new TreeNode(Integer.valueOf(token));
        }
    }
}
