class Solution {
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;

        int res = 0;
        int m = grid.length;
        int n = grid[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == '1') {
                    res++;
                    traverse(grid, i, j);
                }
            }
        }

        return res;
    }

    public void traverse(char[][] grid, int i, int j) {

        // 1. overboundary
        if (i < 0 || i >= grid.length ||
            j < 0 || j >= grid[0].length) {
            return;
        }

        // 2. already visited
        if (grid[i][j] != '1') {
            return;
        }

        // 3. mark as visited
        grid[i][j] = '0';

        // 4. 4 directions DFS
        traverse(grid, i + 1, j); // down
        traverse(grid, i, j - 1); // left
        traverse(grid, i - 1, j); // up
        traverse(grid, i, j + 1); // right
    }
}
