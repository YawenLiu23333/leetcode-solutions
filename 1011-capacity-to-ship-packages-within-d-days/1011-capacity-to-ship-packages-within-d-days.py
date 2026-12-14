class Solution:
    def shipWithinDays(self, weights: list[int], days: int) -> int:
        res = float('inf')
        l, r = max(weights), sum(weights)
        while l <= r:
            m = (l + r) //2
            temp_days = 0
            cur = 0
            for w in weights:
                if cur + w > m:
                    temp_days += 1
                    cur = 0
                cur += w
            temp_days += 1
            if temp_days <= days:
                res = min(res, m)
                r = m - 1
            else:
                l = m + 1
        return res

             