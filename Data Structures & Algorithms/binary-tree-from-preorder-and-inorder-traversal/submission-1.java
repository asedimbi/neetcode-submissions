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

class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        //preorder - root, left, right. first element is the root
        //inorder - left, root, right

        /*                                                                                                      
                               1                                
                            2     3                              
                                      4                         
            pre:  [1, .........]                                                   
            root = 1        
                                mid
            inorder:     [        1         ]   
            leftArray: A[       ] (1) B[       ] :rightArray

            pre: [1, 2, .....]
            inorder LeftSubArray A:  
                        left: [       ] (2) [       ] right                                 
        */
        if(preorder.length == 0 || inorder.length == 0){
            return null;
        }

        TreeNode root = new TreeNode(preorder[0]);
        // System.out.println(Arrays.toString(preorder));
        // System.out.println(Arrays.toString(inorder));
        int mid = -1;
        for (int i = 0; i < inorder.length; i++) {
            if (inorder[i] == preorder[0]) {
                mid = i;
                break;
            }
        }
        // System.out.println("preorder[0]: "+ preorder[0]+ "    mid : " + mid);

        root.left = buildTree(Arrays.copyOfRange(preorder, 1, mid+1), Arrays.copyOfRange(inorder, 0, mid));
        root.right = buildTree(Arrays.copyOfRange(preorder, mid+1, preorder.length), Arrays.copyOfRange(inorder, mid+1, inorder.length));

        return root;

        
    }
}
