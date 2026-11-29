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

    int globalMaxPathSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {

        /*
        Binary Tree - not BST
        max path sum.

        path - any length, connecting from one node to another node
        at a simple root

        values at each node can be pos or negative.
        meaning the sums can reduce as we add a longer path. be careful.

        there can be a larger value if we accumulate one adjascent negative value
        so be ok to go and collect even negative values

        left side may have a path sum so far
        right side may have a path sum so far

        leftPathSum
        rightPathSum

        leftPathSum + root -> may increase or decrease the sum
        rightPathSum + root -> may increaase or decrease the sum

        leftPathSum + root + rightPathSum -> this is one path. this cannot be
        extended by adding more nodes. very important not to add more.
        but only take this value into consideration when computing the ultimate maxsum

        so.

        NonExtendables: at each node we need
        ---------------
        the raw leftPathSum
        the raw rightPathSum
        the leftPathSum + root + rightPathSum
        the raw maxLeftSubTreeSum (do not extend this)
        the raw maxRightSubTreeSum (do not extend this)
        
        Extendables:
        -------------
        the leftPathSum + root
        the rightPathSum + root
        the root value alone. 
            Eg: This could be biggest, and everything else is negative?
        
        any of the extendable / non extendable
        values might be largest so far at this root.
        
        so that one value goes out of this subtree for sure

        next
        either the leftPath+root can be extended by parent
        or     the rightPath+root can be extended by the parent

        In fact, we only need to send one of these two extendible paths.
        either one of them wins or both are equal. 

        so we send out:
        subTreeMax, extendableSubTreeSum

        At a leaf node:
        ---------------

        no left subtree or right subtree.
        we just take the root.

        better to check left not null and right not null in dfs.
        if root is null, we return 0? what if entire tree is negative?

        so we should not enter a place where any root is null.

        */


        /*

        Algo:
        -----

        Check if root is null and return 0 if so.

        Else, we do dfs and return the maxpathsum - can be a global var

        dfs(root, globalMaxPathSum):
        int extendableSubTreeSum = root.val;

        if(there is a left sub tree):
            int extendableLeftSum = dfs(root.left);
            extendableSubTreeSum = Math.max(extendableSubTreeSum, extendableLeftSum + root.val);
            this.globalMaxPathSum = Math.max(this.globalMaxPathSum, extendableSubTreeSum, 
                                extendableLeftSum);

        if(there is a right sub tree):
            int extendableRightSum = dfs(root.right);
            extendableSubTreeSum = Math.max(extendableSubTreeSum, extendableRightSum + root.val);
            this.globalMaxPathSum = Math.max(this.globalMaxPathSum, extendableSubTreeSum, 
                                extendableRightSum);

        if(there are both right and left subtrees):
        this.globalMaxPathSum = Math.max(this.globalMaxPathSum, extendableLeftSum + root.val + extendableRightSum);

        */

        if(root == null){
            return 0;
        }

        dfs(root);
        return this.globalMaxPathSum;
        
    }


    private int dfs(TreeNode root){

        // int extendableSubTreeSum = root.val;
        // int extendableLeftSum = Integer.MIN_VALUE;
        // int extendableRightSum = Integer.MIN_VALUE;

        // if(root.left != null){
        //     extendableLeftSum = dfs(root.left);
        //     extendableSubTreeSum = Math.max(extendableSubTreeSum, extendableLeftSum + root.val);
        //     this.globalMaxPathSum = Math.max(this.globalMaxPathSum, extendableLeftSum);
        // }

        // if(root.right != null){
        //     extendableRightSum = dfs(root.right);
        //     extendableSubTreeSum = Math.max(extendableSubTreeSum, extendableRightSum + root.val);
        //     this.globalMaxPathSum = Math.max(this.globalMaxPathSum, extendableRightSum);
        // }

        // if(root.left != null && root.right != null)
        //     this.globalMaxPathSum = Math.max(this.globalMaxPathSum, extendableLeftSum + root.val + extendableRightSum);
        
        // this.globalMaxPathSum = Math.max(this.globalMaxPathSum, extendableSubTreeSum);

        // return extendableSubTreeSum;

        // Above solution works - Passes all submission cases. Just a bit not-simple to read
        // Below is GPT simplfied, reducing redundant comparisions


        if (root == null)
            return 0;

        int leftSum = Math.max(0, dfs(root.left));
        int rightSum = Math.max(0, dfs(root.right));

        // Non-extendable candidate
        globalMaxPathSum = Math.max(
            globalMaxPathSum,
            leftSum + root.val + rightSum
        );

        // Extendable path
        return root.val + Math.max(leftSum, rightSum);
    }
}
