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
    public int kthSmallest(TreeNode root, int k) {
        // Stack simulates the recursion stack for in-order traversal
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        int count = 0;

        //Loop runs until we've processed all nodes or we found the answer
        while(curr != null || !stack.isEmpty())
        {
            // Go as far left as possible, pushing nodes into the stack.
            // In a BST, the leftMost unvisited node is the smallest univisted value.
            while(curr != null)
            {
                stack.push(curr);
                curr =curr.left;
            }

            // Pop the smallest pending node and "visit" it
            curr = stack.pop();
            count++;

            // found the kth smallest -> return immediately (early exit)

            if(count == k)
            {
                return curr.val;
            }

            // Now explore the right subtree (whcih contiains the next larger value)
            curr = curr.right;
        }
        // should never reach here given 1 <= k <= number of nodes
        return -1;
    }
}
