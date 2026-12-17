class Solution:
    def longestConsecutive(self, nums: list[int]) -> int:
        nums = set(nums)
        res = 0
        for n in nums:
            if n -1 not in nums:
                long = 1
                while n + long in nums:
                    long += 1 
                res = max(long, res)
        return res