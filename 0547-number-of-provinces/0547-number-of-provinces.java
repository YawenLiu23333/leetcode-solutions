class Solution {
    public int findCircleNum(int[][] isConnected) {
        int res = 0;
        Set<Integer> seen = new HashSet<>();

        for(int c= 0; c < isConnected.length; c ++){
            if(!seen.contains(c)){
                dfs(isConnected, c, seen);
                res += 1;
            }
        }
        return res;
    }

    public void dfs(int[][] isConnected, int i, Set<Integer> seen){
        seen.add(i);

        for(int j= 0; j < isConnected.length; j ++){
            if(!seen.contains(j) && isConnected[i][j] == 1){
                dfs(isConnected, j, seen);
            }
        }
    }
    
}