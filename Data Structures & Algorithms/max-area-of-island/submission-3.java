class Solution {
    private static final int[] ROW_DIRS = {-1, 1, 0, 0};
    private static final int[] COL_DIRS = {0, 0, -1, 1};


    public int maxAreaOfIsland(int[][] grid) {
        if(grid == null || grid.length == 0 || grid[0].length == 0)
        {
            return 0;
        }    

        int rows = grid.length;
        int cols = grid[0].length;
        int maxArea = 0;

        for(int row = 0; row < rows; row++)
        {
            for(int col = 0; col < cols; col++)
            {
                if(grid[row][col] == 1)
                {
                    int area = measureIslandArea(grid, row, col);
                    if(area > maxArea)
                    {
                        maxArea = area;
                    }
                }
            }
        }
        return maxArea;
    }
    private int measureIslandArea(int[][] grid, int row, int col)
    {
        int rows = grid.length;
        int cols = grid[0].length;

        if(row < 0 || row >= rows || col < 0 || col >= cols || grid[row][col] == 0)
        {
            return 0;
        }

        grid[row][col] = 0;
        int area = 1;

        for(int dir = 0; dir < 4; dir++)
        {
            int nextRow = row + ROW_DIRS[dir];
            int nextCol = col + COL_DIRS[dir];
            area += measureIslandArea(grid, nextRow, nextCol);
        }
        return area;
    }
}
