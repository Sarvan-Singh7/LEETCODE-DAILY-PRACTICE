class Solution {
    public int findCenter(int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int n = edges.length;
        //as we are here to know a node which has n-1 nodes connected with it and it willbe only one in this graph so got It!
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int edge[] : edges){
            int u = edge[0];
            int v = edge[1];
            map.put(u, map.getOrDefault(u, 0)+1);
            map.put(v, map.getOrDefault(v, 0)+1);
        }

        for(int key : map.keySet()){
            if(map.get(key) == n){
                return key;
            }
        }
        return -1;
    }
}