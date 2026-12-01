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
    private int globalMax;


    public int maxPathSum(TreeNode root) {
        globalMax = Integer.MIN_VALUE;

        maxGain(root);
        return globalMax;    
    }

    private int maxGain(TreeNode node)
    {
        if(node == null)
        {
            return 0;
        }

        int leftGain = Math.max(0, maxGain(node.left));
        int rightGain = Math.max(0, maxGain(node.right));

        // Best path with 'node' as the highest point (may use both left and right children)
        int pathThroughNode = node.val + leftGain + rightGain;
        globalMax = Math.max(globalMax, pathThroughNode);

        // Best single-branch extension for the parent
        return node.val + Math.max(leftGain, rightGain);
    }
}
