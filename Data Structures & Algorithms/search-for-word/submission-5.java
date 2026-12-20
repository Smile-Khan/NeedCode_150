class Solution {
    private static final int[][] DIRS = {
        {1, 0}, {-1, 0}, {0, 1}, {0, -1}
    };

    public boolean exist(char[][] board, String word) {
        if(board == null || board.length == 0 || board[0].length == 0 || word.isEmpty())  

        {
            return false;
        }  

        int rows = board.length;
        int cols = board[0].length;

        for(int r = 0; r < rows; r++)
        {
            for(int c = 0; c < cols; c++)
            {
                if(board[r][c] == word.charAt(0) && dfs(board, word, r, c, 0))
                {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int index)
    {
        if(index == word.length())
        {
            return true;
        }

        if(r < 0 || c < 0 || r >= board.length || c >= board[0].length)
        {
            return false;
        }

        if(board[r][c] != word.charAt(index))
        {
            return false;
        }

        char saved = board[r][c];
        board[r][c] = '#';  // Mark visited for current path

        for(int[] d : DIRS)
        {
            int nr = r + d[0];
            int nc = c + d[1];

            if(dfs(board, word, nr, nc, index + 1))
            {
                board[r][c] = saved;
                return true;
            }
        }
        board[r][c] = saved;    // backtrack
        return false;
    }
}
