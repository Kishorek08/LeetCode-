class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        //here we use the bfs traversal for the answer
        boolean[] visited = new boolean[n];
        Queue<Integer> qu = new LinkedList<>();
        qu.add(0);
        visited[0] = true;
        while(!qu.isEmpty()){
            int node = qu.poll();
            for(int neighbour : rooms.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour] = true;
                    qu.offer(neighbour);
                }
            }
        }
        for(int i = 0;i<n;i++){
            if(!visited[i]) return false;
        }
        return true;
    }
}