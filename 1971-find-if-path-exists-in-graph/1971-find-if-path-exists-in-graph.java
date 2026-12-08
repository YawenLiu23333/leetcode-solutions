class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < edges.length; i ++){
            map.computeIfAbsent(edges[i][0], k -> new ArrayList<>()).add(edges[i][1]);
            map.computeIfAbsent(edges[i][1], k -> new ArrayList<>()).add(edges[i][0]);
        }

        Set<Integer> seen = new HashSet<>();

        return dfs(source, destination, seen, map);
    }

    public boolean dfs(int i, int destination, Set<Integer> seen, Map<Integer, List<Integer>> map){

        seen.add(i);

        if(i == destination){
            return true;
        }

        if(!map.containsKey(i)){
            return false;
        }

        for(int j: map.get(i)){
            if(!seen.contains(j)){
                if(dfs(j, destination, seen, map)){
                    return true;
                }
            }
        }
        return false;
    }
}