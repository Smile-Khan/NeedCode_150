

class Solution {
    private static class TrieNode {
        private final TrieNode[] children = new TrieNode[26];
        private String word;
    }

    private static final int[] ROW_DIRS = {-1, 1, 0, 0};
    private static final int[] COL_DIRS = {0, 0, -1, 1};

    public List<String> findWords(char[][] board, String[] words) {
        List<String> matches = new ArrayList<>();
        if (board == null || board.length == 0 || board[0].length == 0 || words == null || words.length == 0) {
            return matches;
        }

        TrieNode root = buildTrie(words);
        int rows = board.length;
        int cols = board[0].length;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                char startChar = board[row][col];
                TrieNode nextNode = root.children[startChar - 'a'];
                if (nextNode != null) {
                    dfs(board, row, col, nextNode, matches);
                }
            }
        }

        return matches;
    }

    private TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();
        for (String word : words) {
            TrieNode current = root;
            for (int idx = 0; idx < word.length(); idx++) {
                int childIdx = word.charAt(idx) - 'a';
                if (current.children[childIdx] == null) {
                    current.children[childIdx] = new TrieNode();
                }
                current = current.children[childIdx];
            }
            current.word = word;
        }
        return root;
    }

    private void dfs(char[][] board, int row, int col, TrieNode node, List<String> matches) {
        char original = board[row][col];
        if (node.word != null) {
            matches.add(node.word);
            node.word = null; // Deduplicate without needing a HashSet
        }

        board[row][col] = '#';
        int rows = board.length;
        int cols = board[0].length;

        for (int dir = 0; dir < 4; dir++) {
            int nextRow = row + ROW_DIRS[dir];
            int nextCol = col + COL_DIRS[dir];
            if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols) {
                continue;
            }
            char nextChar = board[nextRow][nextCol];
            if (nextChar == '#') {
                continue;
            }
            TrieNode nextNode = node.children[nextChar - 'a'];
            if (nextNode != null) {
                dfs(board, nextRow, nextCol, nextNode, matches);
            }
        }

        board[row][col] = original;
    }
}