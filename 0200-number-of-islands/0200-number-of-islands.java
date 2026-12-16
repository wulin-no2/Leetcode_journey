class Solution {
    public int numIslands(char[][] grid) {
        // for each cell, if it's not visited and not 0, we do a dfs and res++
        int res = 0;
        int n = grid.length;
        int m = grid[0].length;
        for(int i = 0; i < n ; i++){
            for(int j = 0; j < m; j++){
                char temp = grid[i][j];
                if(temp == '1'){
                    traverse(grid, i, j);
                    res++;
                }
            }
        }
        return res;
    }
    public void traverse(char[][] grid, int i , int j){
        // overboundary
        if(i < 0 || j < 0 || i > grid.length - 1 || j > grid[0].length - 1) return;
        // already visited
        if(grid[i][j] != '1') {
            return;
        }
        // mark curr as visit
        grid[i][j] = '0';
        // up left down right
        traverse(grid, i + 1, j);
        traverse(grid, i - 1, j);
        traverse(grid, i, j + 1);
        traverse(grid, i, j - 1);
    }
}