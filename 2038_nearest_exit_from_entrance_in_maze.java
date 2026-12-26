class Pair{
    int row;
    int col;
    int cnt;
    public Pair(int row, int col, int cnt){
        this.row = row;
        this.col = col;
        this.cnt = cnt;
    }
}
//here i have used the BFS traversal
//where i have traversed from the starting cell and move to the neighbouring cell and make them as visited and put them into the queue and do it repeatedly
//if we reach the boundary cell that are free
//we return the cnt
//else we return -1
class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int n = maze.length;
        int m = maze[0].length;
        int[][] vis = new int[n][m];
        Queue<Pair> qu = new LinkedList<>();
        qu.add(new Pair(entrance[0], entrance[1], 0));
        vis[entrance[0]][entrance[1]] = 1;
        while(!qu.isEmpty()){
            int ro = qu.peek().row;
            int co = qu.peek().col;
            int cnt = qu.peek().cnt;
            qu.poll();
            if((ro == 0 || co == 0 || ro == n-1 || co == m-1) && cnt!= 0) return cnt;
            int[] drow = {-1, 0, 1, 0};
            int[] dcol = {0, 1, 0, -1};
            for(int i = 0;i<4;i++){
                int nrow = ro + drow[i];
                int ncol = co + dcol[i];
                if(nrow < n && ncol < m && nrow >= 0 && ncol >= 0 && maze[nrow][ncol] == '.' && vis[nrow][ncol] == 0){
                    vis[nrow][ncol] = 1;
                    qu.add(new Pair(nrow, ncol, cnt+1));
                }
            }
        }
        return -1;
    }
}