class Solution:
    def minCostClimbingStairs(self, cost: list[int]) -> int:
        
        @cache
        def dfs(i):
            if i == len(cost):
                return min(dfs(i -1), dfs(i -2))

            if i == 0:
                return cost[0]

            if i == 1:
                return cost[1]

            take1 = cost[i] + dfs(i - 1)
            take2 = cost[i] + dfs(i - 2)

            return min(take1, take2)

        return dfs(len(cost))
