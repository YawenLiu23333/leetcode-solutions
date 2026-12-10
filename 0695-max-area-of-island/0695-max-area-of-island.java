class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int res = 0;

        Stack <int[]> stack = new Stack<>();
        int[][] direction = {
            {1, 0},
            {0, 1},
            {-1, 0},
            {0, -1}
        };

        for(int row = 0; row < grid.length; row ++){
            for(int col =0; col < grid[0].length; col ++){
                if(grid[row][col] == 1){
                    stack.push(new int[] {row, col});
                    int temp = 1;
                    grid[row][col] = 0;
                    while(!stack.isEmpty()){
                        int[] pair = stack.pop();
                        for(int[] d : direction){
                            int nr = d[0] + pair[0];
                            int nc = d[1] + pair[1];
                            if (nr >= 0 && nr < grid.length && nc >=0 && nc < grid[0].length && grid[nr][nc] == 1){
                                stack.push(new int[] {nr, nc});
                                temp += 1;
                                grid[nr][nc] = 0;
                            }
                        }
                    }
                    res = Math.max(res, temp);
                }
            }
        }
        return res;

    }
}