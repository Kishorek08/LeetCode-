class Solution {
    public void dfs(int inicolor, int row, int col, int color, int[][] ans, int[][] image, int[] drow, int[] dcol){
        ans[row][col] = color;
        int n = image.length;
        int m = image[0].length;
        for(int i = 0;i<4;i++){
            int nrow = row + drow[i];
            int ncol = col + dcol[i];
            if(nrow < n && ncol < m && ncol >= 0 && nrow >= 0 && image[nrow][ncol] == inicolor && ans[nrow][ncol] != color){
                dfs(inicolor, nrow, ncol, color, ans, image, drow, dcol);
            }
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int inicolor = image[sr][sc];
        int[][] ans = image;
        int[] drow = {-1, 0, 1, 0};
        int[] dcol = {0, 1, 0, -1};
        dfs(inicolor, sr, sc, color, ans, image, drow, dcol);
        return ans;
    }
}