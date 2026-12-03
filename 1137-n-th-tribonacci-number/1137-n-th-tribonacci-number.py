class Solution:
    def tribonacci(self, n: int) -> int:
        if n == 0:
            return 0

        if n == 1 or n == 2:
            return 1

        a, b, c = 0, 1, 1

        for i in range(3, n + 1):
            cur = a + b + c

            # Update a, b, c
           
            a = b
            b = c
            c = cur

        return cur