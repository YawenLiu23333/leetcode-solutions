class Solution:
    def decodeString(self, s: str) -> str:
        num = 0
        cur = ""
        stack = []

        for c in s:
            if c.isdigit():
                num = num* 10 + int(c)
            elif c == ']':
                n, curr = stack.pop()
                cur = curr + cur * n
            elif c == '[':
                stack.append((num, cur))
                num = 0
                cur = ""
            else:
                cur += c

        return cur