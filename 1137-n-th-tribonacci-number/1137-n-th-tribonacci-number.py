class Solution:
    def tribonacci(self, n: int) -> int:
        
        @cache
        def dfs(i):
            if i == 0:
                return 0

            if i == 1 or i == 2:
                return 1

            cur = 0
            for j in range(i -3, i):
                cur += dfs(j)

            return cur

        return dfs(n)