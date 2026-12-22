class Solution {
    public boolean isBipartite(int[][] graph) {
       int v = graph.length;
       int[] color = new int[v];
       Arrays.fill(color, -1);
       Queue<Integer> qu = new LinkedList<>();
       for(int i = 0;i<v;i++){
        if(color[i] == -1){
            qu.offer(i);
            color[i] = 0;
            while(!qu.isEmpty()){
                int u = qu.poll();
                for(int s : graph[u]){
                    if(color[s] == -1){
                        color[s] = 1 - color[u];
                        qu.offer(s);
                    }
                    else if(color[s] == color[u]) return false;
                }
            }
        }
       }
       return true;
    }
}