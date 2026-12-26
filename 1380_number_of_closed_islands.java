class Solution {
    public void dfs(int row, int col, int[][] vis, int[][] grid){
        vis[row][col] = 1;
        int n = grid.length;
        int m = grid[0].length;
        int[] drow = {-1, 0, 1, 0};
        int[] dcol = {0, 1, 0, -1};
        for(int i = 0;i<4;i++){
            int nrow = row + drow[i];
            int ncol = col + dcol[i];
            if(nrow < n && ncol < m && ncol >= 0 && nrow >= 0 && vis[nrow][ncol] == 0 && grid[nrow][ncol] == 0) dfs(nrow, ncol, vis, grid);
        }
    }
    public int closedIsland(int[][] grid) {
        int cnt = 0;
        int n = grid.length;
        int m = grid[0].length;
        int[][] vis = new int[n][m];
        for(int i = 0;i<n;i++){
            if(vis[i][0] == 0 && grid[i][0] == 0) dfs(i, 0, vis, grid);
            if(vis[i][m-1] == 0 && grid[i][m-1] == 0) dfs(i, m-1, vis, grid);   
        }
        for(int j = 0;j<m;j++){
            if(vis[0][j] == 0 && grid[0][j] == 0) dfs(0, j, vis, grid);
            if(vis[n-1][j] == 0 && grid[n-1][j] == 0) dfs(n-1, j, vis, grid);
        }
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(vis[i][j] == 0 && grid[i][j] == 0){
                    cnt++;
                    dfs(i, j, vis, grid);
                }
            }
        }
        return cnt;
    }
}