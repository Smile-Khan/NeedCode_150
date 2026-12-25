class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];

        for(char[] row : board)
        {
            Arrays.fill(row, '.');
        }
        backtrack(board, 0, result, n);
        return result;
    }

    private void backtrack(char[][] board, int row, List<List<String>> result, int n)
    {
        if(row == n)
        {
            result.add(constructBoard(board));
            return;
        }

        for(int col = 0; col < n; col++)
        {
            if(isSafe(board, row, col, n))
            {
                board[row][col] = 'Q';
                backtrack(board, row + 1, result, n);
                board[row][col] = '.';
            }
        }
    }
    private boolean isSafe(char[][] board, int row, int col, int n)
    {
        // check column above
        for(int i = 0; i < row; i++)
        {
            if(board[i][col] == 'Q') return false;
        }

        // check upper-left diagonal
        for(int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--)
        {
            if(board[i][j] == 'Q') return false;
        }
        // check upper-right diagonal
        for(int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++)
        {
            if(board[i][j] == 'Q') return false;
        }
        return true;
    }

    private List<String> constructBoard(char[][] board)
    {
        List<String> list = new ArrayList<>();
        for(char[] row : board)
        {
            list.add(new String(row));
        }
        return list;
    }
}
