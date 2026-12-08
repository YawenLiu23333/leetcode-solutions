class Solution:
    def numIslands(self, grid: List[List[str]]) -> int:
        row, col = len(grid), len(grid[0])
        res = 0
        seen = set()
        
        def dfs(r, c):
            seen.add((r,c))
            for (rr, cc) in ((r + 1, c), (r -1, c), (r, c +1), (r, c- 1)):
                if 0 <= rr < row and 0 <= cc < col and (rr, cc) not in seen and grid[rr][cc] == '1':
                    dfs(rr, cc)


        for nr in range(row):
            for nc in range(col):
                if (nr, nc) not in seen and grid[nr][nc] == '1':
                    dfs(nr, nc)
                    res += 1

        return res
