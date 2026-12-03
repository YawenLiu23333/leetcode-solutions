class Solution:
    def minCostClimbingStairs(self, cost: list[int]) -> int:

        @cache
        def dfs(i):
            if i >= len(cost):
                return 0

            take1 = cost[i] + dfs(i + 1)
            take2 = cost[i] + dfs(i + 2)

            return min(take1, take2)

        return min(dfs(0), dfs(1))
