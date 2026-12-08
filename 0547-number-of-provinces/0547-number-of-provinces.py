class Solution:
    def findCircleNum(self, isConnected: List[List[int]]) -> int:
        res = 0
        seen = set()

        def dfs(i):
            seen.add(i)

            for j in range(len(isConnected)):
                if j not in seen and isConnected[i][j] == 1:
                    dfs(j)

        for c in range(len(isConnected)):
            if c not in seen:
                dfs(c)
                res += 1
        
        return res