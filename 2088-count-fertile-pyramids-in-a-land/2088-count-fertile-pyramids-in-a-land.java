class Solution {
    public int countPyramids(int[][] grid) {
        int[][] copy = copyGrid(grid);
        int result = countInverted(copy);
        
        reverseRows(grid);
        result += countInverted(grid);    
        
        return result;
    }

    private int countInverted(int[][] grid) {
        int result = 0;
        int rows = grid.length;
        int cols = grid[0].length;

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols - 1; j++) {
                if (grid[i][j] != 0 && grid[i - 1][j] != 0) {
                    grid[i][j] = Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1]) + 1;
                    result += grid[i][j] - 1;
                }
            }
        }
        return result;
    }

    private void reverseRows(int[][] grid) {
        int top = 0;
        int bottom = grid.length - 1;
        while (top < bottom) {
            int[] temp = grid[top];
            grid[top] = grid[bottom];
            grid[bottom] = temp;
            top++;
            bottom--;
        }
    }

    private int[][] copyGrid(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] copy = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(grid[i], 0, copy[i], 0, cols);
        }
        return copy;
    }
}
