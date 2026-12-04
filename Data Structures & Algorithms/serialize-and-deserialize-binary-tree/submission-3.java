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

public class Codec {

    private static final String SEP = ",";
    private static final String NULL_NODE = "#";

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder output = new StringBuilder();
        buildString(root, output);
        return output.toString();
    }

    private void buildString(TreeNode node, StringBuilder output)
    {
        if(node == null)
        {
            output.append(NULL_NODE).append(SEP);
            return;
        }

        output.append(node.val).append(SEP);
        buildString(node.left, output);
        buildString(node.right, output);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data == null || data.isEmpty())
        {
            return null;
        }

        String[] tokens = data.split(SEP);
        int[] index = new int[1];
        return buildTree(tokens, index);
    }

    private TreeNode buildTree(String[] tokens, int[] index)
    {
        if(index[0] >= tokens.length)
        {
            return null;
        }

        String token = tokens[index[0]++];
        if(token.equals(NULL_NODE))
        {
            return null;
        }

        
        TreeNode node = new TreeNode(Integer.parseInt(token));
        node.left = buildTree(tokens, index);
        node.right = buildTree(tokens, index);
        return node;
    }
}
