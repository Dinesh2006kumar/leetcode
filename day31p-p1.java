class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
         if(source==destination){
            return true;
         }
         List<List<Integer>> adjList = new ArrayList<>();
         for(int i=0;i<n;i++){
            adjList.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            adjList.get(edges[i][0]).add(edges[i][1]);
            adjList.get(edges[i][1]).add(edges[i][0]);
        }
        boolean isVisit[] = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.offer(source);
        while(!q.isEmpty()){
            int node = q.poll();
            if(!isVisit[node]){
                isVisit[node] = true;
            }
            for(int i=0;i<adjList.get(node).size();i++){
                int v = adjList.get(node).get(i);
                if(!isVisit[v]){
                    q.offer(v);
                    isVisit[v] = true;
                }
                if(v==destination){
                    return true;
                }
            }
        }
        return false;
    }
}