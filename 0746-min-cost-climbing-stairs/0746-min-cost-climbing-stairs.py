class Solution:
    def minCostClimbingStairs(self, cost: list[int]) -> int:
        prev2, prev1 = cost[0], cost[1]

        for i in range(2, len(cost)):
            
            cur = min(prev2, prev1) + cost[i]
            prev2 = prev1
            prev1 = cur

        return min(prev1, prev2)