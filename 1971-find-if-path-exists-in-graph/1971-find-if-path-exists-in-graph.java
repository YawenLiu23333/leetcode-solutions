class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < edges.length; i ++){
            map.computeIfAbsent(edges[i][0], k -> new ArrayList<>()).add(edges[i][1]);
            map.computeIfAbsent(edges[i][1], k -> new ArrayList<>()).add(edges[i][0]);
        }

        Set<Integer> seen = new HashSet<>();
        Stack<Integer> stack = new Stack<>();

        if(source == destination){
            return true;
        }
        seen.add(source);
        stack.push(source);

        while(!stack.isEmpty()){
            int temp = stack.pop();
       
            for(int z: map.getOrDefault(temp, Collections.emptyList())){
                if(z == destination){
                return true;
                }
                if(!seen.contains(z)){
                    seen.add(z);
                    stack.push(z);
                }
                
            }
        }
        return false;
    }
}