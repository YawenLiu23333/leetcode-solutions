class Solution:
    def decodeString(self, s: str) -> str:
        stack = []
        num = 0
        cur = ""

        for c in s:
            if c.isdigit():
                num = num * 10 + int(c)

            elif c == "[":
                # Save current state
                # Reset working variables
                stack.append((num, cur))
                num = 0
                cur = ""

            elif c == "]":
                # Retrieve previous state
                # Decode and combine strings
                n, temp = stack.pop()
                cur = temp + cur * n 

            else:
                cur += c

        return cur